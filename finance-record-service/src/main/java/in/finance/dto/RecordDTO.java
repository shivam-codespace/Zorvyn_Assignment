package in.finance.dto;


import lombok.Data;

import java.time.LocalDate;

@Data
public class RecordDTO {
    private Long userId;
    private Double amount;
    private String type;
    private String category;
    private LocalDate date;
    private String notes;
}