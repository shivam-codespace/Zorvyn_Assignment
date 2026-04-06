package in.finance.kafka.service;

 

import in.finance.constant.AppConstant;
import in.finance.entities.Record;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, Record> kafkaTemplate;


    public String sendRecordEvent(Record record) {
        kafkaTemplate.send(AppConstant.TOPIC, record);
        return "Msg published to kafka Topic";
    }
}