package com.dufuna.berlin.ogooluwaakinleye.tax.service;

import com.dufuna.berlin.ogooluwaakinleye.tax.entity.TaxBracket;
import com.dufuna.berlin.ogooluwaakinleye.tax.repository.TaxBracketRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaxCalculationServiceImplTest {

    @Mock
    private TaxBracketRepository taxBracketRepository;

    @InjectMocks
    private TaxCalculationServiceImpl taxCalculationService;

    // Prepare sample tax brackets for tests that need them
    private void mockTaxBrackets() {

        List<TaxBracket> brackets = List.of(
                new TaxBracket(
                        new BigDecimal("0"),
                        new BigDecimal("18200"),
                        new BigDecimal("0"),
                        new BigDecimal("0")
                ),
                new TaxBracket(
                        new BigDecimal("18200"),
                        new BigDecimal("37000"),
                        new BigDecimal("0.19"),
                        new BigDecimal("0")
                ),
                new TaxBracket(
                        new BigDecimal("37000"),
                        new BigDecimal("90000"),
                        new BigDecimal("0.325"),
                        new BigDecimal("3571.81")
                ),
                new TaxBracket(
                        new BigDecimal("90000"),
                        new BigDecimal("180000"),
                        new BigDecimal("0.37"),
                        new BigDecimal("20796.49")
                ),
                new TaxBracket(
                        new BigDecimal("180000"),
                        null,
                        new BigDecimal("0.45"),
                        new BigDecimal("54096.12")
                )
        );

        when(taxBracketRepository.findAll()).thenReturn(brackets);
    }

    @Test
    void shouldCalculateCorrectTaxForIncomeOf50000() {

        mockTaxBrackets();

        BigDecimal income = new BigDecimal("50000");

        BigDecimal result = taxCalculationService.calculateTax(income);

        assertEquals(new BigDecimal("7796.81"), result);
    }

    @Test
    void shouldCalculateCorrectTaxForIncomeOf20000() {

        mockTaxBrackets();

        BigDecimal income = new BigDecimal("20000");

        BigDecimal result = taxCalculationService.calculateTax(income);

        assertEquals(new BigDecimal("342.00"), result);
    }

    @Test
    void shouldReturnZeroTaxForIncomeOf10000() {

        mockTaxBrackets();

        BigDecimal income = new BigDecimal("10000");

        BigDecimal result = taxCalculationService.calculateTax(income);

        assertEquals(new BigDecimal("0.00"), result);
    }

    @Test
    void shouldThrowExceptionForNegativeIncome() {

        BigDecimal income = new BigDecimal("-5000");

        assertThrows(
                IllegalArgumentException.class,
                () -> taxCalculationService.calculateTax(income)
        );
    }

    @Test
    void shouldThrowExceptionForNullIncome() {

        assertThrows(
                IllegalArgumentException.class,
                () -> taxCalculationService.calculateTax(null)
        );
    }
}
