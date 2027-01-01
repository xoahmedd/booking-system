package com.xopoirier.booking_system.booking.internal.repositories;

import java.time.Instant;
import java.util.List;

import com.xopoirier.booking_system.booking.api.BookingStatus;
import com.xopoirier.booking_system.booking.internal.entities.Booking;
import com.xopoirier.booking_system.shared.BaseRepo;

public interface BookingRepository extends BaseRepo<Booking, Long>{
    List<Booking> findAllByStatusAndExpiresAtBefore(BookingStatus status,Instant now);
    List<Booking> findAllByUserId(Long userId);
}
