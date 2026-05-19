package com.FunTix.booking_service.dto;

import java.time.LocalDateTime;

public record ErrorResponse(String HttpStatus, String message, LocalDateTime timestamp) {}
