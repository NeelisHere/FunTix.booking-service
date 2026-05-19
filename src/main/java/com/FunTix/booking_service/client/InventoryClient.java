package com.FunTix.booking_service.client;

import com.FunTix.booking_service.dto.EventInventoryResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "inventory-service")
public interface InventoryClient {
    @GetMapping(path = "/api/v1/inventory/events/{eventId}")
    EventInventoryResponse findById(
            @PathVariable(name = "eventId") Long eventId,
            @RequestHeader(value = "X-Roles") String roles
    );
}
