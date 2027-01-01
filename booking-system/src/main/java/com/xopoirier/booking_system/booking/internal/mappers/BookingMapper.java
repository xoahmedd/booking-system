package com.xopoirier.booking_system.booking.internal.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.xopoirier.booking_system.booking.api.BookingDto;
import com.xopoirier.booking_system.booking.internal.dtos.BookingItemResponse;
import com.xopoirier.booking_system.booking.internal.dtos.BookingResponse;
import com.xopoirier.booking_system.booking.internal.entities.Booking;
import com.xopoirier.booking_system.booking.internal.entities.BookingItem;

@Mapper(componentModel = "spring")
public interface BookingMapper {

    @Mapping(target = "items", source = "items")
    BookingResponse toBookingResponse(Booking booking, List<BookingItem> items);

    @Mapping(
        target = "subtotal",
        expression = "java(bookingItem.getUnitPrice().multiply(java.math.BigDecimal.valueOf(bookingItem.getQuantity())))"
    )
    BookingItemResponse toBookingItemResponse(BookingItem bookingItem);

    BookingDto toBookingDto(Booking booking);
}