package com.xopoirier.booking_system.booking.internal.services;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.booking.internal.entities.Booking;
import com.xopoirier.booking_system.booking.internal.entities.BookingItem;
import com.xopoirier.booking_system.booking.internal.entities.BookingStatus;
import com.xopoirier.booking_system.booking.internal.repositories.BookingItemRepository;
import com.xopoirier.booking_system.booking.internal.repositories.BookingRepository;
import com.xopoirier.booking_system.event.api.ReservationService;

import jakarta.transaction.Transactional;

@Service
public class BookingExpirationService {

    private final BookingRepository bookingRepository;
    private final BookingItemRepository bookingItemRepository;
    private final ReservationService reservationService;

    public BookingExpirationService(BookingRepository bookingRepository, BookingItemRepository bookingItemRepository, ReservationService reservationService) {
        this.bookingRepository = bookingRepository;
        this.bookingItemRepository = bookingItemRepository;
        this.reservationService = reservationService;
    }

    @Transactional
    public void expireBookings() {

        List<Booking> expiredBookings = bookingRepository.findAllByStatusAndExpiresAtBefore(BookingStatus.PENDING_PAYMENT, Instant.now());

        for (Booking booking : expiredBookings) {

            List<BookingItem> items = bookingItemRepository.findAllByBooking_BookingId(booking.getBookingId());

            for (BookingItem item : items) {
                reservationService.cancelTickets(item.getTicketTierId(), item.getQuantity());
            }

            booking.setStatus(BookingStatus.EXPIRED);
        }
    }
    
}
