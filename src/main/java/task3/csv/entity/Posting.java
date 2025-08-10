package task3.csv.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Posting {
    private Long matDoc;
    private Integer item;
    private LocalDate docDate;
    private LocalDate pstngDate;
    private String materialDescription;
    private Integer quantity;
    private String bun;
    private BigDecimal amountLc;
    private String currency;
    private String userName;
    private boolean authorizedSupply;
}

