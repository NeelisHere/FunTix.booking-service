package com.FunTix.booking_service.mapper;

import com.FunTix.booking_service.dto.BookingEvent;
import com.FunTix.booking_service.dto.BookingRequest;
import com.FunTix.booking_service.dto.BookingResponse;
import com.FunTix.booking_service.dto.EventInventoryResponse;

public class BookingMapper {
    public static BookingEvent createBookingEvent(BookingRequest bookingRequest, EventInventoryResponse eventInventoryResponse) {
        return BookingEvent.builder()
                .customerId(bookingRequest.getCustomerId())
                .eventId(bookingRequest.getEventId())
                .ticketCount(bookingRequest.getTicketCount())
                .totalPrice(bookingRequest.getTicketCount() * eventInventoryResponse.getTicketPrice())
                .build();
    }

    public static BookingResponse createBookingResponse(BookingRequest bookingRequest, EventInventoryResponse eventInventoryResponse) {
        return BookingResponse.builder()
                .customerId(bookingRequest.getCustomerId())
                .eventId(bookingRequest.getEventId())
                .ticketCount(bookingRequest.getTicketCount())
                .totalPrice(bookingRequest.getTicketCount() * eventInventoryResponse.getTicketPrice())
                .build();
    }
}
