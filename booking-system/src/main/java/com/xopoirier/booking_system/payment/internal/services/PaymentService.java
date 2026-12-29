package com.xopoirier.booking_system.payment.internal.services;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xopoirier.booking_system.payment.api.PaymentConfirmation;
import com.xopoirier.booking_system.payment.api.PaymentResult;
import com.xopoirier.booking_system.payment.internal.entities.Payment;
import com.xopoirier.booking_system.payment.internal.entities.PaymentStatus;
import com.xopoirier.booking_system.payment.internal.repositories.PaymentRepository;
import com.xopoirier.booking_system.shared.exceptions.BadRequestException;

@Service
public class PaymentService implements PaymentConfirmation {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    @Transactional
    public PaymentResult createPayment(Long bookingId, BigDecimal amount, String idempotencyKey) {

        Payment payment = paymentRepository.findByIdempotencyKey(idempotencyKey).orElse(null);

        if (payment != null) {

            if (!Objects.equals(payment.getBookingId(), bookingId) || payment.getAmount().compareTo(amount) != 0) {
                throw new BadRequestException("The payment doesn't match the original request");
            }
            return new PaymentResult(payment.getStatus() == PaymentStatus.COMPLETED, payment.getTransactionReference(), idempotencyKey);
        }

        payment = new Payment();
        payment.setBookingId(bookingId);
        payment.setAmount(amount);
        payment.setCurrency("EGP");
        payment.setStatus(PaymentStatus.PENDING);
        payment.setIdempotencyKey(idempotencyKey);
        payment.setCreatedAt(Instant.now());
        
        payment = paymentRepository.save(payment);

        // Simulate successful payment
        payment.setStatus(PaymentStatus.COMPLETED);
        payment.setPaidAt(Instant.now());
        payment.setTransactionReference("TEST-" + payment.getPaymentId());

        payment = paymentRepository.save(payment);

        return new PaymentResult(true, payment.getTransactionReference(), idempotencyKey);
    }
}