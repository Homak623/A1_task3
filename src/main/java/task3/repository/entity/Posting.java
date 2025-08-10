package task3.repository.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "postings")
public class Posting {

    @Id
    @Column(name = "mat_doc")
    private String matDoc;

    @Column(name = "item")
    private Integer item;

    @Column(name = "doc_date", columnDefinition = "DATE")
    private LocalDate docDate;

    @Column(name = "pstng_date", columnDefinition = "DATE")
    private LocalDate pstngDate;

    @Column(name = "material_description")
    private String materialDescription;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "bun")
    private String bun;

    @Column(name = "amount_lc")
    private BigDecimal amountLc;

    @Column(name = "crcy")
    private String currency;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "authorized_supply")
    private boolean authorizedSupply;
}
