package com.dufuna.berlin.ogooluwaakinleye.tax.service;
import com.dufuna.berlin.ogooluwaakinleye.tax.entity.TaxBracket;
import java.util.List;

import java.math.BigDecimal;

public interface TaxCalculationService {

    BigDecimal calculateTax(BigDecimal income);

    List<TaxBracket> getAllBrackets();

}
