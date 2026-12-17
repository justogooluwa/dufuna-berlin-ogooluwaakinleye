package com.dufuna.berlin.ogooluwaakinleye.tax.controller;

import com.dufuna.berlin.ogooluwaakinleye.tax.dto.TaxCalculationRequest;
import com.dufuna.berlin.ogooluwaakinleye.tax.dto.TaxCalculationResponse;
import com.dufuna.berlin.ogooluwaakinleye.tax.entity.TaxBracket;
import com.dufuna.berlin.ogooluwaakinleye.tax.service.TaxCalculationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/tax")
public class TaxController {

    private final TaxCalculationService taxCalculationService;

    public TaxController(TaxCalculationService taxCalculationService) {
        this.taxCalculationService = taxCalculationService;
    }

    // POST: Calculate tax using JSON
    @PostMapping("/calculate")
    public TaxCalculationResponse calculateTax(
            @RequestBody TaxCalculationRequest request) {

        if (request == null || request.getIncome() == null) {
            throw new IllegalArgumentException("Income is required.");
        }

        return calculate(request.getIncome());
    }

    // GET: Calculate tax using query parameter
    @GetMapping("/calculate")
    public TaxCalculationResponse calculateTaxByIncome(
            @RequestParam BigDecimal income) {

        return calculate(income);
    }

    // Shared calculation logic
    private TaxCalculationResponse calculate(BigDecimal income) {

        if (income == null || income.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Income cannot be null or negative."
            );
        }

        BigDecimal tax =
                taxCalculationService.calculateTax(income);

        return new TaxCalculationResponse(income, tax);
    }

    // GET: Retrieve tax brackets
    @GetMapping("/brackets")
    public List<TaxBracket> getTaxBrackets() {
        return taxCalculationService.getAllBrackets();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleInvalidIncome(
            IllegalArgumentException exception) {

        return ResponseEntity.badRequest()
                .body(exception.getMessage());
    }
}
