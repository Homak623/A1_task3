package task3.repository.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import task3.repository.enums.PeriodType;

import lombok.Data;

@Data
public class PostingCriteria {
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate date;
    private PeriodType periodType;
    private Boolean authorizedOnly;
}