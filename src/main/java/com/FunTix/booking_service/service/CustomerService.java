package com.FunTix.booking_service.service;

import com.FunTix.booking_service.entity.Customer;
import com.FunTix.booking_service.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;


@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerService {
    public final CustomerRepository customerRepository;

    public Customer register(Jwt jwt) {
        Customer customer = customerRepository
                .findByKeycloakId(jwt.getSubject())
                .orElse(null);
        if (customer == null) {
            customer = Customer.builder()
                    .keycloakId(jwt.getSubject())
                    .email(jwt.getClaimAsString("email"))
                    .name(jwt.getClaimAsString("given_name") + " " + jwt.getClaimAsString("family_name"))
                    .username(jwt.getClaimAsString("preferred_username"))
                    .build();
            return customerRepository.save(customer);
        } else return customer;
    }
}
