package com.agro.app.price.purchasepoint;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;

public class PurchasePointNotFoundException extends ErrorResponseException {

    public PurchasePointNotFoundException(Long purchasePointId) {
        super(HttpStatus.NOT_FOUND, problem(purchasePointId), null);
    }

    private static ProblemDetail problem(Long purchasePointId) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND, "Nie znaleziono punktu skupu o id " + purchasePointId);
        problem.setTitle("Punkt skupu nie istnieje");
        problem.setProperty("purchasePointId", purchasePointId);
        return problem;
    }
}
