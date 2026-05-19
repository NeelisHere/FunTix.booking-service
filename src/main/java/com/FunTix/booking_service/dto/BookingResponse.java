package com.FunTix.booking_service.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookingResponse {
    Long customerId;
    Long eventId;
    Long ticketCount;
    Double totalPrice;
}
