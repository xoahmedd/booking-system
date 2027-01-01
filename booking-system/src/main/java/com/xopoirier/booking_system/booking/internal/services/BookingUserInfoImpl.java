package com.xopoirier.booking_system.booking.internal.services;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.booking.api.BookingUserInfo;
import com.xopoirier.booking_system.booking.internal.entities.Booking;
import com.xopoirier.booking_system.booking.internal.repositories.BookingRepository;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;

@Service
public class BookingUserInfoImpl implements BookingUserInfo{
    private final BookingRepository bookingRepository;
    public BookingUserInfoImpl(BookingRepository bookingRepository) {
        this.bookingRepository=bookingRepository;
    }
    @Override
    public Long getUserId(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()->new NotFoundException("booking not found with id: " + bookingId));
        return booking.getUserId();
    }
    
}
