package com.agro.app.price.pricequote;

import com.agro.app.price.product.Product;
import com.agro.app.price.purchasepoint.PurchasePoint;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "price_quote")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class PriceQuote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "price_quote_id")
    private Long priceQuoteId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "purchase_point_id", nullable = false)
    private PurchasePoint purchasePoint;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(name = "price", nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(name = "unit_of_measure", nullable = false, length = 20)
    private UnitOfMeasure unitOfMeasure;

    @Column(name = "valid_from", nullable = false)
    private Instant validFrom;

    public PriceQuote(PurchasePoint purchasePoint, Product product, BigDecimal price,
                      UnitOfMeasure unitOfMeasure, Instant validFrom) {
        this.purchasePoint = purchasePoint;
        this.product = product;
        this.price = price;
        this.unitOfMeasure = unitOfMeasure;
        this.validFrom = validFrom;
    }
}
