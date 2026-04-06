package in.finance.service;

import java.util.List;
import in.finance.entities.Record;

import in.finance.dto.RecordDTO;

public interface RecordService {
	public Record createRecord(RecordDTO dto);
	public List<Record> getAllRecords();
	public Record getRecord(Long id);
	public void deleteRecord(Long id);
	
}
