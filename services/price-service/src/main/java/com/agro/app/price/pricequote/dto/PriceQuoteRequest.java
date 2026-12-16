package com.agro.app.price.pricequote.dto;

import com.agro.app.price.pricequote.PriceQuote;
import com.agro.app.price.pricequote.UnitOfMeasure;
import com.agro.app.price.product.Product;
import com.agro.app.price.purchasepoint.PurchasePoint;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record PriceQuoteRequest(
        @NotNull(message = "Purchase point ID is required")
        Long purchasePointId,
        @NotNull(message = "Product ID is required")
        Long productId,
        @NotNull(message = "Price is required")
        @Positive(message = "Price must be a positive number")
        @Digits(integer = 10, fraction = 2, message = "Price must have a maximum of 10 digits and 2 decimal places")
        BigDecimal price,
        @NotNull(message = "Date is required")
        OffsetDateTime validFrom,
        @NotNull(message = "Unit of measure is required")
        UnitOfMeasure unitOfMeasure) {

    public PriceQuote toPriceQuote(PurchasePoint purchasePoint, Product product) {
        return new PriceQuote(purchasePoint,product,price,unitOfMeasure,validFrom.toInstant());
    }
}
