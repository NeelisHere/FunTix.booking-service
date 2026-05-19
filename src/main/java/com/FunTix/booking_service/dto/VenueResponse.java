package com.FunTix.booking_service.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class VenueResponse {
    private Long id;
    private String name;
    private String address;
    private Long totalCapacity;
}
