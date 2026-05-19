package com.FunTix.booking_service.client;

import com.FunTix.booking_service.dto.BookingEvent;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class SqsClient {
    private final SqsTemplate sqsTemplate;
    public static final String BOOKING_ORDER_CREATE_QUEUE = "funtix-prod-booking-order-create";

    public void send(BookingEvent bookingEvent) {
        log.info("Booking event: {} being sent...", bookingEvent);
        sqsTemplate.send(BOOKING_ORDER_CREATE_QUEUE, bookingEvent);
    }
}
