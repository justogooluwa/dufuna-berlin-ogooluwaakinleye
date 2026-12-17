package com.dufuna.berlin.ogooluwaakinleye.tax.controller;

import com.dufuna.berlin.ogooluwaakinleye.tax.dto.TaxCalculationRequest;
import com.dufuna.berlin.ogooluwaakinleye.tax.dto.TaxCalculationResponse;
import com.dufuna.berlin.ogooluwaakinleye.tax.entity.TaxBracket;
import com.dufuna.berlin.ogooluwaakinleye.tax.service.TaxCalculationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tax")
public class TaxController {

    private final TaxCalculationService taxCalculationService;

    public TaxController(
            TaxCalculationService taxCalculationService) {

        this.taxCalculationService = taxCalculationService;
    }

    @PostMapping("/calculate")
    public TaxCalculationResponse calculateTax(
            @RequestBody TaxCalculationRequest request) {

        var tax = taxCalculationService.calculateTax(
                request.getIncome()
        );

        return new TaxCalculationResponse(
                request.getIncome(),
                tax
        );
    }

    @GetMapping("/brackets")
    public List<TaxBracket> getTaxBrackets() {

        return taxCalculationService.getAllBrackets();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleInvalidIncome(
            IllegalArgumentException exception) {

        return ResponseEntity
                .badRequest()
                .body(exception.getMessage());
    }
}
