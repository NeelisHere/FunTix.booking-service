package com.FunTix.booking_service.service;

import com.FunTix.booking_service.client.InventoryClient;
import com.FunTix.booking_service.client.SqsClient;
import com.FunTix.booking_service.dto.BookingEvent;
import com.FunTix.booking_service.dto.BookingRequest;
import com.FunTix.booking_service.dto.BookingResponse;
import com.FunTix.booking_service.dto.EventInventoryResponse;
import com.FunTix.booking_service.entity.Role;
import com.FunTix.booking_service.exception.CustomerNotFoundException;
import com.FunTix.booking_service.exception.EventNotFoundException;
import com.FunTix.booking_service.exception.NotEnoughInventoryException;
import com.FunTix.booking_service.mapper.BookingMapper;
import com.FunTix.booking_service.repository.CustomerRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;


@Service
@Slf4j
@RequiredArgsConstructor
public class BookingService {
    private final CustomerRepository customerRepository;
    private final InventoryClient inventoryClient;
    private final SqsClient sqsClient;

    public BookingResponse createBooking(BookingRequest bookingRequest) {
        if (!customerRepository.existsById(bookingRequest.getCustomerId())) {
            throw new CustomerNotFoundException(bookingRequest.getCustomerId(), HttpStatus.NOT_FOUND);
        }
        EventInventoryResponse inventoryResponse = null;
        try {
            inventoryResponse = inventoryClient.findById(bookingRequest.getEventId(), Role.ADMIN.toString());
        } catch (FeignException e) {
            ObjectMapper mapper = new ObjectMapper();
            try {
                Map<String, String> error = mapper.readValue(e.contentUTF8(), Map.class);
                throw new EventNotFoundException(error.get("message"), HttpStatus.NOT_FOUND);
            } catch (JsonProcessingException ex) {
                log.error(ex.getMessage());
            }
        }
        log.info("inventory response: {}", inventoryResponse);

        if (inventoryResponse.getCapacity() < bookingRequest.getTicketCount()) {
            throw new NotEnoughInventoryException(
                    inventoryResponse.getCapacity(),
                    bookingRequest.getTicketCount(),
                    HttpStatus.BAD_REQUEST
            );
        }
        final BookingEvent bookingEvent = BookingMapper.createBookingEvent(bookingRequest, inventoryResponse);
        sqsClient.send(bookingEvent);
        return BookingMapper.createBookingResponse(bookingRequest, inventoryResponse);
    }
}
