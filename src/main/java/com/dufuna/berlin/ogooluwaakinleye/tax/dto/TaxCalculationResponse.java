
package com.dufuna.berlin.ogooluwaakinleye.tax.dto;

import java.math.BigDecimal;

public class TaxCalculationResponse {

    private BigDecimal income;
    private BigDecimal tax;

    public TaxCalculationResponse(BigDecimal income, BigDecimal tax) {
        this.income = income;
        this.tax = tax;
    }

    public BigDecimal getIncome() {
        return income;
    }

    public BigDecimal getTax() {
        return tax;
    }
}
