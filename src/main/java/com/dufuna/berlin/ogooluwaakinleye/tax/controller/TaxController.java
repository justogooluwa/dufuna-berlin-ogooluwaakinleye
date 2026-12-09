package com.dufuna.berlin.ogooluwaakinleye.tax.controller;

import com.dufuna.berlin.ogooluwaakinleye.tax.dto.TaxCalculationRequest;
import com.dufuna.berlin.ogooluwaakinleye.tax.dto.TaxCalculationResponse;
import com.dufuna.berlin.ogooluwaakinleye.tax.entity.TaxBracket;
import com.dufuna.berlin.ogooluwaakinleye.tax.repository.TaxBracketRepository;
import com.dufuna.berlin.ogooluwaakinleye.tax.service.TaxCalculationService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tax")
public class TaxController {

    private final TaxCalculationService taxCalculationService;
    private final TaxBracketRepository taxBracketRepository;

    public TaxController(
            TaxCalculationService taxCalculationService,
            TaxBracketRepository taxBracketRepository) {

        this.taxCalculationService = taxCalculationService;
        this.taxBracketRepository = taxBracketRepository;
    }

    @PostMapping("/calculate")
    public TaxCalculationResponse calculateTax(
            @RequestBody TaxCalculationRequest request) {

        var tax = taxCalculationService.calculateTax(request.getIncome());

        return new TaxCalculationResponse(request.getIncome(), tax);
    }

    @GetMapping("/brackets")
    public List<TaxBracket> getTaxBrackets() {
        return taxBracketRepository.findAll();
    }
}
