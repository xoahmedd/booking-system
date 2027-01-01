package com.xopoirier.booking_system.booking.api;

import java.util.List;


public interface CurrentUserBookings {
    List<BookingDto> getBookingsOfUser(Long userId);
}
