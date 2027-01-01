package com.xopoirier.booking_system.payment.internal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xopoirier.booking_system.payment.api.PaymentResult;
import com.xopoirier.booking_system.payment.internal.dtos.CreatePaymentRequest;
import com.xopoirier.booking_system.payment.internal.services.PaymentService;
import com.xopoirier.booking_system.shared.exceptions.BadRequestException;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService) {
        this.paymentService=paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResult> createPayment(
            @RequestHeader(value = "Idempotency-Key", required = false) String idempotencyKey,
            @Valid @RequestBody CreatePaymentRequest request) {

        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            throw new BadRequestException("Idempotency-Key header is required");
        }

        PaymentResult result = paymentService.createPayment(
                request.bookingId(),
                request.amount(),
                idempotencyKey
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
    
}
