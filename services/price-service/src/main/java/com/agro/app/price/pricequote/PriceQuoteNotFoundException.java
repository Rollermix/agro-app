package com.agro.app.price.pricequote;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;

public class PriceQuoteNotFoundException extends ErrorResponseException {
    public PriceQuoteNotFoundException(Long id) {
        super(HttpStatus.NOT_FOUND, problem(id), null);
    }

    public static ProblemDetail problem(Long id) {
       ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, "Price quote not found with id: " + id);
       problemDetail.setTitle("Price quote not found");
       problemDetail.setProperty("priceQuoteId", id);
       return problemDetail;
    }

}
