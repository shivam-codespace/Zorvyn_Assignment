package in.finance.DTO;

import java.time.LocalDate;

 

import lombok.Data;

@Data
public class RecordDTO {
	
	private Long id;

    private Long userId;

    private Double amount;

    private String type; // INCOME / EXPENSE

    private String category;
    
    private LocalDate date;

    private String notes;
}
