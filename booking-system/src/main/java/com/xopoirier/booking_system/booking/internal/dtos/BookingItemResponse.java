package com.xopoirier.booking_system.booking.internal.dtos;

import java.math.BigDecimal;

public record BookingItemResponse (
    Long bookingItemId,
    Long ticketTierId,
    int quantity,
    BigDecimal unitPrice,
    BigDecimal subtotal
) {}
