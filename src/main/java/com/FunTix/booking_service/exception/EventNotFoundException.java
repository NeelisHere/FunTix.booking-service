package com.FunTix.booking_service.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class EventNotFoundException extends RuntimeException {
    private final HttpStatus httpStatus;

    public EventNotFoundException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }
}
