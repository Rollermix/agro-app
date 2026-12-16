package com.agro.app.price.pricequote;

import java.math.BigDecimal;

public enum UnitOfMeasure {
    TONNE(Dimension.MASS, new BigDecimal(1000)),
    DECITONNE(Dimension.MASS, new BigDecimal(100)),
    KILOGRAM(Dimension.MASS, BigDecimal.ONE),
    LITRE(Dimension.VOLUME, BigDecimal.ONE);

    private final Dimension dimension;
    private final BigDecimal conversionFactor;

    UnitOfMeasure(Dimension dimension, BigDecimal conversionFactor) {
        this.dimension = dimension;
        this.conversionFactor = conversionFactor;
    }
}
