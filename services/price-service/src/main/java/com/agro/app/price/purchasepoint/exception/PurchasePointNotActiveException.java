package com.agro.app.price.purchasepoint.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;


public class PurchasePointNotActiveException extends ErrorResponseException {
    public PurchasePointNotActiveException(Long purchasePointId) {
        super(HttpStatus.UNPROCESSABLE_CONTENT, problem(purchasePointId), null);
    }

    private static ProblemDetail problem(Long purchasePointId) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT,
                "Purchase point is not active");
        problemDetail.setTitle("Purchase point is not active");
        problemDetail.setProperty("purchasePointId", purchasePointId);
        return problemDetail;
    }
}
