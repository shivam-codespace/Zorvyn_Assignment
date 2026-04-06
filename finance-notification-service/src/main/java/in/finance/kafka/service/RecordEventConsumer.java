package in.finance.kafka.service;


import in.finance.DTO.RecordDTO;
import in.finance.entities.Notification;
import in.finance.repository.NotificationRepository;
import in.finance.service.NotificationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class RecordEventConsumer {
	
	@Autowired
	private Record record;

    @Autowired
    private NotificationRepository repository;

    @Autowired
    private NotificationService notificationService;

    @KafkaListener(topics = "record-events", groupId = "notification-group")
    public void consume(RecordDTO record) {

        String message = "You have a new " + record.getType() +
                " of ₹" + record.getAmount() +
                " in category " + record.getCategory();

        try {
            notificationService.sendNotification(record.getUserId(), message);

            repository.save(Notification.builder()
                    .userId(record.getUserId())
                    .message(message)
                    .status("SENT")
                    .createdAt(LocalDateTime.now())
                    .build());

        } catch (Exception e) {

            repository.save(Notification.builder()
                    .userId(record.getUserId())
                    .message(message)
                    .status("FAILED")
                    .createdAt(LocalDateTime.now())
                    .build());
        }
    }
}