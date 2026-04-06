package in.finance.repository;

 
import in.finance.entities.Record;
 
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecordRepository extends JpaRepository<Record, Long> {
}