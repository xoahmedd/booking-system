package com.xopoirier.booking_system.booking.internal.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.booking.api.BookingDto;
import com.xopoirier.booking_system.booking.api.CurrentUserBookings;
import com.xopoirier.booking_system.booking.internal.entities.Booking;
import com.xopoirier.booking_system.booking.internal.mappers.BookingMapper;
import com.xopoirier.booking_system.booking.internal.repositories.BookingRepository;

@Service
public class CurrentUserBookingImpl implements CurrentUserBookings{
    final private BookingRepository bookingRepository;
    final private BookingMapper bookingMapper;
    public CurrentUserBookingImpl(BookingRepository bookingRepository, BookingMapper bookingMapper) {
        this.bookingRepository=bookingRepository;
        this.bookingMapper=bookingMapper;
    }
    @Override
    public List<BookingDto> getBookingsOfUser(Long userId) {
        List<Booking> bookings = bookingRepository.findAllByUserId(userId);
        return bookings.stream().map(bookingMapper::toBookingDto).toList();
    }
    
}
