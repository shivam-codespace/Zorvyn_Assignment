package in.finance.rest;

import in.finance.dto.RecordDTO;
import in.finance.entities.Record;
import in.finance.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class RecordController {

    @Autowired
    private RecordService service;

    @PostMapping
    public Record create(@RequestBody RecordDTO dto) {
        return service.createRecord(dto);
    }

    @GetMapping
    public List<Record> getAll() {
        return service.getAllRecords();
    }

    @GetMapping("/{id}")
    public Record getOne(@PathVariable Long id) {
        return service.getRecord(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteRecord(id);
        return "Deleted Successfully";
    }
}