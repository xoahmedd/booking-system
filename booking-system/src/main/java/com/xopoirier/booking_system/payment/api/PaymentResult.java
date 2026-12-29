package com.xopoirier.booking_system.payment.api;

public record PaymentResult(
    boolean successful,
    String transactionReference,
    String idempotencyKey
) {}
