package com.agro.app.price.pricequote;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PriceQuoteRepository extends JpaRepository<PriceQuote, Long> {
}
