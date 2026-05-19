package com.FunTix.booking_service.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class NotEnoughInventoryException extends RuntimeException {
    private final HttpStatus httpStatus;

    public NotEnoughInventoryException(Long capacityCount, Long inventoryRequestCount, HttpStatus httpStatus) {
        super(String.format("Inventory: available=%d, requested=%d - No inventory available!", capacityCount, inventoryRequestCount));
        this.httpStatus = httpStatus;
    }
}
