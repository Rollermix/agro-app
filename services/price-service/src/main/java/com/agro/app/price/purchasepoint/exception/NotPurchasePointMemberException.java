package com.agro.app.price.purchasepoint.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;

public class NotPurchasePointMemberException extends ErrorResponseException {
    public NotPurchasePointMemberException(Long purchasePointId) {
        super(HttpStatus.FORBIDDEN, problem(purchasePointId), null);
    }

    private static ProblemDetail problem(Long purchasePointId) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.FORBIDDEN,
                "User is not a member of purchase point");
        problemDetail.setTitle("User is not a member of purchase point");
        problemDetail.setProperty("purchasePointId", purchasePointId);
        return problemDetail;
    }
}
