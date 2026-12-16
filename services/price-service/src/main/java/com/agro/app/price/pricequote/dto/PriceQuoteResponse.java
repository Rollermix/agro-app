package com.agro.app.price.pricequote.dto;

import com.agro.app.price.pricequote.PriceQuote;
import com.agro.app.price.pricequote.UnitOfMeasure;


import java.math.BigDecimal;
import java.time.Instant;

public record PriceQuoteResponse(Long priceQuoteId, Long productId, Long purchasePointId, BigDecimal price,
                                 UnitOfMeasure unitOfMeasure, Instant validFrom) {


    public static PriceQuoteResponse mapToResponse(PriceQuote priceQuote) {
        return new PriceQuoteResponse(priceQuote.getPriceQuoteId(),priceQuote.getProduct().getProductId(),
               priceQuote.getPurchasePoint().getPurchasePointId(),
                priceQuote.getPrice(), priceQuote.getUnitOfMeasure(), priceQuote.getValidFrom());
    }
}
