package com.dufuna.berlin.ogooluwaakinleye.tax.config;

import com.dufuna.berlin.ogooluwaakinleye.tax.entity.TaxBracket;
import com.dufuna.berlin.ogooluwaakinleye.tax.repository.TaxBracketRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class TaxBracketDataLoader {

    @Bean
    CommandLineRunner loadTaxBrackets(
            TaxBracketRepository repository) {

        return args -> {

            if (repository.count() == 0) {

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

                repository.saveAll(brackets);

                System.out.println("Tax brackets successfully loaded!");
            }
        };
    }
}
