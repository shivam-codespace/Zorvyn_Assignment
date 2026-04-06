package in.finance.kafka.service;


import in.finance.DTO.RecordDTO;
import in.finance.constant.AppConstant;
import in.finance.entities.MonthlySummary;
import in.finance.repository.MonthlySummaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
 

import java.time.LocalDate;

@Component
public class RecordEventConsumer {

    @Autowired
    private MonthlySummaryRepository repository;
    
//    @KafkaListener(topics = AppConstant.TOPIC,groupId = AppConstant.GROUP_ID)
//	public void subscriberMsg(RecordDTO record) {
//		System.out.println("***Msg recieved from kafka***");
//		System.out.println(record);
//	}

    @KafkaListener(topics = "record-events", groupId = "analytics-group")
    public void consume(RecordDTO record) {

        String month = record.getDate().toString().substring(0, 7);

        MonthlySummary summary = repository
                .findByUserIdAndMonth(record.getUserId(), month)
                .orElse(MonthlySummary.builder()
                        .userId(record.getUserId())
                        .month(month)
                        .totalIncome(0.0)
                        .totalExpense(0.0)
                        .build());

        if ("INCOME".equals(record.getType())) {
            summary.setTotalIncome(summary.getTotalIncome() + record.getAmount());
        } else {
            summary.setTotalExpense(summary.getTotalExpense() + record.getAmount());
        }

        repository.save(summary);
    }
}
