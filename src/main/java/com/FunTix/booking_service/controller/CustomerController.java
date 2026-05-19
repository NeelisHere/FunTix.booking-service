package com.FunTix.booking_service.controller;

import com.FunTix.booking_service.dto.BookingResponse;
import com.FunTix.booking_service.entity.Customer;
import com.FunTix.booking_service.entity.Role;
import com.FunTix.booking_service.service.CustomerService;
import com.FunTix.booking_service.utils.AllowRoles;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(path = "/api/v1/customers")
@SecurityRequirement(name = "bearerAuth")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @GetMapping("/register")
    @AllowRoles(value = { Role.USER, Role.ADMIN, Role.SERVICE_DESK })
    public ResponseEntity<Customer> register(@AuthenticationPrincipal Jwt jwt) {
        Customer savedCustomer = customerService.register(jwt);
        return ResponseEntity.ok(savedCustomer);
    }
}
