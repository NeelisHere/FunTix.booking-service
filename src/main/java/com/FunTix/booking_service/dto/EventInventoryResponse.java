package com.FunTix.booking_service.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EventInventoryResponse {
    Long id;
    String name;
    Long capacity;
    VenueResponse venue;
    Double ticketPrice;
}
