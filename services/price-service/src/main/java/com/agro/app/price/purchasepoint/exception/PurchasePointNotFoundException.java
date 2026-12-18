package com.agro.app.price.purchasepoint.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;

public class PurchasePointNotFoundException extends ErrorResponseException {

    public PurchasePointNotFoundException(Long purchasePointId) {
        super(HttpStatus.NOT_FOUND, problem(purchasePointId), null);
    }

    private static ProblemDetail problem(Long purchasePointId) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND, "Purchase point not found with id: " + purchasePointId);
        problem.setTitle("Purchase point not found");
        problem.setProperty("purchasePointId", purchasePointId);
        return problem;
    }
}
