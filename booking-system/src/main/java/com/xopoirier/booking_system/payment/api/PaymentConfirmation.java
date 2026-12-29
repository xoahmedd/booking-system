package com.xopoirier.booking_system.payment.api;

import java.math.BigDecimal;

public interface PaymentConfirmation {
    PaymentResult createPayment(Long bookingId, BigDecimal amount, String idempotencyKey);
}
