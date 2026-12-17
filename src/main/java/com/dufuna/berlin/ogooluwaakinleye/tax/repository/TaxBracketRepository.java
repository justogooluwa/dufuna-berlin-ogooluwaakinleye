package com.dufuna.berlin.ogooluwaakinleye.tax.repository;

import com.dufuna.berlin.ogooluwaakinleye.tax.entity.TaxBracket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaxBracketRepository
        extends JpaRepository<TaxBracket, Long> {

}
