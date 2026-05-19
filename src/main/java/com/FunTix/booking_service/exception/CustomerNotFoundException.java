package com.FunTix.booking_service.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class CustomerNotFoundException extends RuntimeException {
    private final HttpStatus httpStatus;

    public CustomerNotFoundException(Long customerId, HttpStatus httpStatus) {
        super(String.format("Customer: %d not found!", customerId));
        this.httpStatus = httpStatus;
    }
}