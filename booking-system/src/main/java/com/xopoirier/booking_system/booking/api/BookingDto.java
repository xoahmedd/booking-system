package com.xopoirier.booking_system.booking.api;

public record BookingDto(
    Long bookingId,
    Long userId,
    BookingStatus status
) {}
