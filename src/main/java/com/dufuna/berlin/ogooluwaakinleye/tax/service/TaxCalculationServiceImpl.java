package com.dufuna.berlin.ogooluwaakinleye.tax.service;

import com.dufuna.berlin.ogooluwaakinleye.tax.entity.TaxBracket;
import com.dufuna.berlin.ogooluwaakinleye.tax.repository.TaxBracketRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;

@Service
public class TaxCalculationServiceImpl implements TaxCalculationService {

    private final TaxBracketRepository taxBracketRepository;

    public TaxCalculationServiceImpl(TaxBracketRepository taxBracketRepository) {
        this.taxBracketRepository = taxBracketRepository;
    }

    @Override
    public BigDecimal calculateTax(BigDecimal income) {

        if (income == null || income.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Income cannot be null or negative");
        }

        List<TaxBracket> brackets = getAllBrackets();

        TaxBracket applicableBracket = brackets.stream()
                .filter(bracket ->
                        income.compareTo(bracket.getMinimumIncome()) >= 0)
                .max(Comparator.comparing(TaxBracket::getMinimumIncome))
                .orElseThrow(() ->
                        new IllegalStateException("No applicable tax bracket found"));

        BigDecimal taxableAmount = income.subtract(
                applicableBracket.getMinimumIncome()
        );

        BigDecimal additionalTax = taxableAmount.multiply(
                applicableBracket.getTaxRate()
        );

        return applicableBracket.getBaseTax()
                .add(additionalTax)
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public List<TaxBracket> getAllBrackets() {
        return taxBracketRepository.findAll();
    }
}
