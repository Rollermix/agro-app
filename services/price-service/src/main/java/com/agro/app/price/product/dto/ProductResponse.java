package com.agro.app.price.product.dto;

import com.agro.app.price.product.Product;

public record ProductResponse(Long productId, String productName) {

    public static ProductResponse mapToResponse(Product product) {
        return new ProductResponse(product.getProductId(), product.getProductName());
    }
}
