package com.xopoirier.booking_system.booking.internal.dtos;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateBookingRequest(

    @NotEmpty
    List<@Valid BookingItemRequest> items
    
) {

    public record BookingItemRequest(

        @NotNull
        Long ticketTierId,

        @NotNull
        @Positive
        int quantity

    ) {}

}