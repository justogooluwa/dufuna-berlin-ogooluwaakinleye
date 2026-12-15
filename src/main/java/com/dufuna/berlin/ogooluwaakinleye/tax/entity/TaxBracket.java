package com.dufuna.berlin.ogooluwaakinleye.tax.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tax_brackets")
public class TaxBracket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal minimumIncome;

    @Column(precision = 15, scale = 2)
    private BigDecimal maximumIncome;

    @Column(nullable = false, precision = 5, scale = 4)
    private BigDecimal taxRate;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal baseTax;

    public TaxBracket() {
    }

    public TaxBracket(BigDecimal minimumIncome,
                      BigDecimal maximumIncome,
                      BigDecimal taxRate,
                      BigDecimal baseTax) {
        this.minimumIncome = minimumIncome;
        this.maximumIncome = maximumIncome;
        this.taxRate = taxRate;
        this.baseTax = baseTax;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getMinimumIncome() {
        return minimumIncome;
    }

    public void setMinimumIncome(BigDecimal minimumIncome) {
        this.minimumIncome = minimumIncome;
    }

    public BigDecimal getMaximumIncome() {
        return maximumIncome;
    }

    public void setMaximumIncome(BigDecimal maximumIncome) {
        this.maximumIncome = maximumIncome;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }

    public BigDecimal getBaseTax() {
        return baseTax;
    }

    public void setBaseTax(BigDecimal baseTax) {
        this.baseTax = baseTax;
    }
}
