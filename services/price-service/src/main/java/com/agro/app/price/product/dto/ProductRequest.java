package com.agro.app.price.product.dto;

import com.agro.app.price.product.Product;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.util.StringUtils;

import java.util.Locale;

public record ProductRequest(
        @NotBlank(message = "Product name is required")
        @Size(max = 255, message = "Product name must not exceed 255 characters")
        String productName) {

    public Product mapFromRequest() {
        String normalized = productName.strip().toLowerCase(Locale.ROOT);
        return new Product(StringUtils.capitalize(normalized));
    }
}
