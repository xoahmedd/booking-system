package com.xopoirier.booking_system.booking.internal.repositories;

import java.util.List;

import com.xopoirier.booking_system.booking.internal.entities.BookingItem;
import com.xopoirier.booking_system.shared.BaseRepo;

public interface BookingItemRepository extends BaseRepo<BookingItem, Long>{
    List<BookingItem> findAllByBooking_BookingId(Long bookingId);
}
