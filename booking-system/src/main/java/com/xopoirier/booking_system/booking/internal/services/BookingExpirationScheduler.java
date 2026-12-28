package com.xopoirier.booking_system.booking.internal.services;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BookingExpirationScheduler {

    private final BookingExpirationService expirationService;

    public BookingExpirationScheduler(BookingExpirationService expirationService) {
        this.expirationService = expirationService;
    }

    @Scheduled(fixedRate = 60000)
    public void expireBookings() {
        expirationService.expireBookings();
    }
}
