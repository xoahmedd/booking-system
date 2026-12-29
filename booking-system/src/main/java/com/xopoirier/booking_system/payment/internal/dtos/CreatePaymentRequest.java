package com.xopoirier.booking_system.payment.internal.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreatePaymentRequest(
    @NotNull
    Long bookingId,

    @NotBlank
    String paymentMethod
) {}