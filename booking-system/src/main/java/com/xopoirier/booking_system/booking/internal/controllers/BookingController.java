package com.xopoirier.booking_system.booking.internal.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xopoirier.booking_system.booking.internal.dtos.BookingResponse;
import com.xopoirier.booking_system.booking.internal.dtos.CreateBookingRequest;
import com.xopoirier.booking_system.booking.internal.services.BookingService;

import jakarta.validation.Valid;




@RestController
@RequestMapping("/booking")
public class BookingController {
    private final BookingService bookingService;
    public BookingController(BookingService bookingService) {
        this.bookingService=bookingService;
    }

    @GetMapping()
    public ResponseEntity<List<BookingResponse>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getBookingById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }
    
    @PostMapping()
    public ResponseEntity<BookingResponse> createBooking(@Valid @RequestBody CreateBookingRequest createBookingRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.createBooking(createBookingRequest));
    }
    
    @PatchMapping("/{id}/confirm")
    public ResponseEntity<BookingResponse> confirmBooking(@PathVariable Long id, @RequestHeader("Idempotency-Key") String idempotencyKey){
        return ResponseEntity.ok(bookingService.confirmBookingById(id, idempotencyKey));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long id){
        bookingService.cancelBookingById(id);
        return ResponseEntity.noContent().build();
    }
    
}
