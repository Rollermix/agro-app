package com.agro.app.price.product;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;

public class ProductNotFoundException extends ErrorResponseException {
    public ProductNotFoundException(Long productId) {
        super(HttpStatus.NOT_FOUND, problem(productId), null);
    }

    private static ProblemDetail problem(Long productId) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND, "Product not found with id: " + productId);
        problem.setTitle("Product not found");
        problem.setProperty("productId", productId);
        return problem;
    }
}
