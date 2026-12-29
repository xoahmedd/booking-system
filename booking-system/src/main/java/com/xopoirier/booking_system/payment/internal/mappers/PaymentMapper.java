package com.xopoirier.booking_system.payment.internal.mappers;

import org.mapstruct.Mapper;

import com.xopoirier.booking_system.payment.internal.dtos.PaymentResponse;
import com.xopoirier.booking_system.payment.internal.entities.Payment;

@Mapper(componentModel="spring")
public interface PaymentMapper {
    PaymentResponse toPaymentResponse(Payment payment);
}
