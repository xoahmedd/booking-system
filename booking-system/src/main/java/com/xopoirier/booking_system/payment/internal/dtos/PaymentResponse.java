package com.xopoirier.booking_system.payment.internal.dtos;

import java.math.BigDecimal;
import java.time.Instant;

import com.xopoirier.booking_system.payment.internal.entities.PaymentStatus;

public record PaymentResponse(
    Long paymentId,
    Long bookingId,
    BigDecimal amount,
    String currency,
    PaymentStatus status,
    String paymentMethod,
    String transactionReference,
    Instant createdAt,
    Instant paidAt
) {}
