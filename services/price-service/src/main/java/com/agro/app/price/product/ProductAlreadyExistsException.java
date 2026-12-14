package com.agro.app.price.product;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;

public class ProductAlreadyExistsException extends ErrorResponseException {

    public ProductAlreadyExistsException(String productName) {
        super(HttpStatus.CONFLICT, problem(productName), null);
    }

    private static ProblemDetail problem(String productName) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT, "Product already exists: " + productName);
        problem.setTitle("Product already exists");
        problem.setProperty("productName", productName);
        return problem;
    }
}
