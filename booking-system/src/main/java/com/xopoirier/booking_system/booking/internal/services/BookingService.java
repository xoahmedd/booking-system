package com.xopoirier.booking_system.booking.internal.services;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xopoirier.booking_system.booking.api.BookingConfirmedEvent;
import com.xopoirier.booking_system.booking.api.BookingStatus;
import com.xopoirier.booking_system.booking.internal.dtos.BookingResponse;
import com.xopoirier.booking_system.booking.internal.dtos.CreateBookingRequest;
import com.xopoirier.booking_system.booking.internal.entities.Booking;
import com.xopoirier.booking_system.booking.internal.entities.BookingItem;
import com.xopoirier.booking_system.booking.internal.mappers.BookingMapper;
import com.xopoirier.booking_system.booking.internal.repositories.BookingItemRepository;
import com.xopoirier.booking_system.booking.internal.repositories.BookingRepository;
import com.xopoirier.booking_system.event.api.EventInfo;
import com.xopoirier.booking_system.event.api.ReservationService;
import com.xopoirier.booking_system.payment.api.PaymentConfirmation;
import com.xopoirier.booking_system.payment.api.PaymentResult;
import com.xopoirier.booking_system.security.api.CurrentUserProvider;
import com.xopoirier.booking_system.shared.exceptions.BadRequestException;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;



@Service
public class BookingService{
    private final BookingRepository bookingRepository;
    private final BookingItemRepository bookingItemRepository;
    private final ReservationService reservationService;
    private final EventInfo eventInfo;
    private final BookingMapper bookingMapper;
    private final PaymentConfirmation paymentConfirmation;
    private final ApplicationEventPublisher eventPublisher;
    private final CurrentUserProvider currentUserProvider;
    
    public BookingService(BookingRepository bookingRepository, ReservationService reservationService, EventInfo eventInfo, BookingItemRepository bookingItemRepository, BookingMapper bookingMapper, PaymentConfirmation paymentConfirmation, ApplicationEventPublisher eventPublisher, CurrentUserProvider currentUserProvider) {
        this.bookingRepository=bookingRepository;
        this.reservationService=reservationService;
        this.eventInfo=eventInfo;
        this.bookingItemRepository=bookingItemRepository;
        this.bookingMapper=bookingMapper;
        this.paymentConfirmation=paymentConfirmation;
        this.eventPublisher=eventPublisher;
        this.currentUserProvider=currentUserProvider;
    }
    
    @Transactional
    public BookingResponse createBooking(CreateBookingRequest createBookingRequest)
    {
        BigDecimal bookingCost = BigDecimal.ZERO;
        List<BookingItem> bookingItems = new ArrayList<>();
        for (CreateBookingRequest.BookingItemRequest item : createBookingRequest.items()) {
            
            BigDecimal unitPrice = eventInfo.ticketTierPrice(item.ticketTierId());

            BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(item.quantity()));

            bookingCost = bookingCost.add(subtotal);

            reservationService.reserveTickets(item.ticketTierId(), item.quantity());

            BookingItem bookingItem = new BookingItem();
            bookingItem.setTicketTierId(item.ticketTierId());
            bookingItem.setQuantity(item.quantity());
            bookingItem.setUnitPrice(unitPrice);

            bookingItems.add(bookingItem);
        }
        Booking booking = new Booking();
        booking.setUserId(currentUserProvider.getCurrentUserId());
        booking.setStatus(BookingStatus.PENDING_PAYMENT);
        booking.setTotalAmount(bookingCost);
        booking.setCreatedAt(Instant.now());
        booking.setExpiresAt(booking.getCreatedAt().plus(Duration.ofMinutes(10)));
        Booking savedBooking = bookingRepository.save(booking);
        for (BookingItem item : bookingItems) {
            item.setBooking(savedBooking);
        }
        bookingItemRepository.saveAll(bookingItems);
        return bookingMapper.toBookingResponse(savedBooking, bookingItems);
    }

    @Transactional
    public void cancelBookingById(Long bookingId){
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()->new NotFoundException("booking not found with id: " + bookingId));
        checkBookingOwnership(booking);
        if (!(booking.getStatus()==BookingStatus.PENDING_PAYMENT)){
            throw new BadRequestException("can't cancel non pending booking");
        }
        List<BookingItem> bookingItems = bookingItemRepository.findAllByBooking_BookingId(bookingId);
        for (BookingItem item : bookingItems){
            reservationService.cancelTickets(item.getTicketTierId(), item.getQuantity());
        }
        booking.setStatus(BookingStatus.CANCELLED);
        booking.setCancelledAt(Instant.now());
    }

    @Transactional
    public BookingResponse confirmBookingById(Long bookingId, String idempotencyKey){
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()->new NotFoundException("booking not found with id: " + bookingId));
        checkBookingOwnership(booking);
        if (!(booking.getStatus()==BookingStatus.PENDING_PAYMENT)){
            throw new BadRequestException("can't confirm non pending booking");
        }

        if (Instant.now().isAfter(booking.getExpiresAt())) {
            throw new BadRequestException("booking has expired");
        }
        
        List<BookingItem> bookingItems = bookingItemRepository.findAllByBooking_BookingId(bookingId);
        for (BookingItem item : bookingItems){
            reservationService.confirmTickets(item.getTicketTierId(), item.getQuantity());
        }
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setConfirmedAt(Instant.now());
        PaymentResult result = paymentConfirmation.createPayment(bookingId, booking.getTotalAmount(), idempotencyKey);
        if (!result.successful()){
            throw new BadRequestException("payment was not succesful");
        }
        //ticketing
        List<BookingConfirmedEvent.Item> eventItems = bookingItems.stream()
            .map(item -> new BookingConfirmedEvent.Item(item.getTicketTierId(), item.getQuantity()))
            .toList();
        eventPublisher.publishEvent(new BookingConfirmedEvent(bookingId, eventItems));
        return bookingMapper.toBookingResponse(booking, bookingItems);
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll()
            .stream()
            .map(booking -> {
                List<BookingItem> items = bookingItemRepository.findAllByBooking_BookingId(booking.getBookingId());
                return bookingMapper.toBookingResponse(booking, items);
            })
            .toList();
    }

    @Transactional(readOnly = true)
    public BookingResponse getBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
            .orElseThrow(() -> new NotFoundException("booking not found with id: " + bookingId));
        checkBookingOwnership(booking);
        List<BookingItem> items = bookingItemRepository.findAllByBooking_BookingId(bookingId);
        return bookingMapper.toBookingResponse(booking, items);
    }

    private void checkBookingOwnership(Booking booking) {

        if (currentUserProvider.isCurrentUserAdmin()) {
            return;
        }

        Long currentUserId = currentUserProvider.getCurrentUserId();

        if (!Objects.equals(booking.getUserId(), currentUserId)) {
            throw new AccessDeniedException(
                "You are not allowed to access this booking."
            );
        }
    }


}
