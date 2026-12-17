package com.dufuna.berlin.ogooluwaakinleye.tax;

import com.dufuna.berlin.ogooluwaakinleye.tax.entity.TaxBracket;
import com.dufuna.berlin.ogooluwaakinleye.tax.repository.TaxBracketRepository;
import com.dufuna.berlin.ogooluwaakinleye.tax.service.TaxCalculationService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:taxtest;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class TaxCalculationIntegrationTest {

    @Autowired
    private TaxBracketRepository taxBracketRepository;

    @Autowired
    private TaxCalculationService taxCalculationService;

    @Test
    void shouldLoadTaxBracketsIntoDatabase() {

        List<TaxBracket> brackets =
                taxBracketRepository.findAll();

        assertEquals(5, brackets.size());
    }

    @Test
    void shouldPersistCorrectTaxRate() {

        TaxBracket bracket = taxBracketRepository.findAll()
                .stream()
                .filter(b -> b.getMinimumIncome()
                        .compareTo(new BigDecimal("37000")) == 0)
                .findFirst()
                .orElseThrow();

        assertEquals(
                0,
                new BigDecimal("0.3300")
                        .compareTo(bracket.getTaxRate())
        );
    }

    @Test
    void shouldCalculateTaxCorrectly() {

        BigDecimal income = new BigDecimal("50000");

        BigDecimal actualTax =
                taxCalculationService.calculateTax(income);

        assertEquals(
                0,
                new BigDecimal("7862.81")
                        .compareTo(actualTax)
        );
    }

    @Test
    void shouldPersistCorrectBaseTaxValues() {

        List<TaxBracket> brackets =
                taxBracketRepository.findAll();

        assertTrue(brackets.stream().anyMatch(
                b -> b.getBaseTax().compareTo(
                        new BigDecimal("3572.81")) == 0
        ));

        assertTrue(brackets.stream().anyMatch(
                b -> b.getBaseTax().compareTo(
                        new BigDecimal("20797.49")) == 0
        ));

        assertTrue(brackets.stream().anyMatch(
                b -> b.getBaseTax().compareTo(
                        new BigDecimal("54097.12")) == 0
        ));
    }
}
