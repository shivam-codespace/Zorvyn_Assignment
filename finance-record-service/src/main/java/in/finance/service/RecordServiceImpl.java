package in.finance.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.finance.entities.Record;
import in.finance.dto.RecordDTO;
import in.finance.kafka.service.KafkaProducerService;
import in.finance.repository.RecordRepository;

@Service
public class RecordServiceImpl implements RecordService{
	
	@Autowired
    private RecordRepository repository;

    @Autowired
    private KafkaProducerService kafkaProducer;


	@Override
	public Record createRecord(RecordDTO dto) {
		 
		 Record record = Record.builder()
	                .userId(dto.getUserId())
	                .amount(dto.getAmount())
	                .type(dto.getType())
	                .category(dto.getCategory())
	                .date(dto.getDate())
	                .notes(dto.getNotes())
	                .build();

	        Record saved = repository.save(record);

	        kafkaProducer.sendRecordEvent(saved);

	        return saved;
	}

	@Override
	public List<Record> getAllRecords() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	@Override
	public Record getRecord(Long id) {
		// TODO Auto-generated method stub
		return repository.findById(id).orElseThrow();
	}

	@Override
	public void deleteRecord(Long id) {
		// TODO Auto-generated method stub
		repository.deleteById(id);
	}

}
