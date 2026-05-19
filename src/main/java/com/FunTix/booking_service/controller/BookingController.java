package com.FunTix.booking_service.controller;

import com.FunTix.booking_service.dto.BookingRequest;
import com.FunTix.booking_service.dto.BookingResponse;
import com.FunTix.booking_service.entity.Role;
import com.FunTix.booking_service.service.BookingService;
import com.FunTix.booking_service.utils.AllowRoles;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(path = "/api/v1/booking")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @Parameters({
        @Parameter(
            name = "X-Roles",
            in = ParameterIn.HEADER,
            required = true,
            schema = @Schema(type = "string")
        )
    })
    @PostMapping(path = "/create", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @AllowRoles(value = { Role.USER, Role.ADMIN, Role.SERVICE_DESK })
    public ResponseEntity<BookingResponse> createBooking(@RequestBody BookingRequest bookingRequest) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(bookingService.createBooking(bookingRequest));
    }
}
