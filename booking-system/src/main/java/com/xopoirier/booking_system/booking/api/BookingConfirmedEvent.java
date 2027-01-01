package com.xopoirier.booking_system.booking.api;

import java.util.List;

public record BookingConfirmedEvent(
    Long bookingId,
    List<Item> items
) {
    public record Item(Long ticketTierId, int quantity) {}
}
