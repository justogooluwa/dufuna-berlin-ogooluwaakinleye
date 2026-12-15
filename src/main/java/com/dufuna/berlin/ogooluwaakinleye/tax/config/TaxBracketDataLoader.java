package com.dufuna.berlin.ogooluwaakinleye.tax.config;

import com.dufuna.berlin.ogooluwaakinleye.tax.entity.TaxBracket;
import com.dufuna.berlin.ogooluwaakinleye.tax.repository.TaxBracketRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class TaxBracketDataLoader {

    private static final Logger logger =
            LoggerFactory.getLogger(TaxBracketDataLoader.class);

    @Bean
    CommandLineRunner loadTaxBrackets(
            TaxBracketRepository repository) {

        return args -> {

            if (repository.count() == 0) {

                List<TaxBracket> brackets = List.of(

                        new TaxBracket(
                                new BigDecimal("0.00"),
                                new BigDecimal("18200.00"),
                                new BigDecimal("0.0000"),
                                new BigDecimal("0.00")
                        ),

                        new TaxBracket(
                                new BigDecimal("18200.00"),
                                new BigDecimal("37000.00"),
                                new BigDecimal("0.1900"),
                                new BigDecimal("0.00")
                        ),

                        new TaxBracket(
                                new BigDecimal("37000.00"),
                                new BigDecimal("90000.00"),
                                new BigDecimal("0.3250"),
                                new BigDecimal("3572.00")
                        ),

                        new TaxBracket(
                                new BigDecimal("90000.00"),
                                new BigDecimal("180000.00"),
                                new BigDecimal("0.3700"),
                                new BigDecimal("20797.00")
                        ),

                        new TaxBracket(
                                new BigDecimal("180000.00"),
                                null,
                                new BigDecimal("0.4500"),
                                new BigDecimal("54097.00")
                        )
                );

                repository.saveAll(brackets);

                logger.info("Tax brackets successfully loaded!");
            }
        };
    }
}
