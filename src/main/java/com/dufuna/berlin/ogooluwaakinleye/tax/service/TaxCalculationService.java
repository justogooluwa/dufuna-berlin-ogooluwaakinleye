package com.dufuna.berlin.ogooluwaakinleye.tax.service;

import java.math.BigDecimal;

public interface TaxCalculationService {

    BigDecimal calculateTax(BigDecimal income);

}
