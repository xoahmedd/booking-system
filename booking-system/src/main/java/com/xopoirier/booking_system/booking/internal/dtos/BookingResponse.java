package com.xopoirier.booking_system.booking.internal.dtos;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record BookingResponse (
    Long bookingId,
    String status,
    BigDecimal totalAmount,
    Instant createdAt,
    Instant expiresAt,
    Instant confirmedAt,
    Instant cancelledAt,
    List<BookingItemResponse> items
) {}
