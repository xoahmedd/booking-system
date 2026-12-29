package com.xopoirier.booking_system.payment.internal.repositories;

import java.util.List;
import java.util.Optional;

import com.xopoirier.booking_system.payment.internal.entities.Payment;
import com.xopoirier.booking_system.payment.internal.entities.PaymentStatus;
import com.xopoirier.booking_system.shared.BaseRepo;

public interface PaymentRepository extends BaseRepo<Payment, Long> {
    List<Payment> findAllByBookingId(Long bookingId);
    List<Payment> findAllByStatus(PaymentStatus status);
    Optional<Payment> findByTransactionReference(String transactionReference);
    Boolean existsByBookingIdAndStatus(Long bookingId, PaymentStatus status); 
    Boolean existsByIdempotencyKey(String idempotencyKey);
    Optional<Payment> findByIdempotencyKey(String idempotencyKey);
}
