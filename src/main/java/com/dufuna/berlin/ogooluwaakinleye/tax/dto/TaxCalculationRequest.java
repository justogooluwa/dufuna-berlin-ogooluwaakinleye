package com.dufuna.berlin.ogooluwaakinleye.tax.dto;

import java.math.BigDecimal;

public class TaxCalculationRequest {

    private BigDecimal income;

    public TaxCalculationRequest() {
    }

    public BigDecimal getIncome() {
        return income;
    }

    public void setIncome(BigDecimal income) {
        this.income = income;
    }
}
