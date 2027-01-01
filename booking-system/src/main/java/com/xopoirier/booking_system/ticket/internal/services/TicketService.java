package com.xopoirier.booking_system.ticket.internal.services;

import java.util.List;
import java.util.Objects;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.booking.api.BookingDto;
import com.xopoirier.booking_system.booking.api.BookingUserInfo;
import com.xopoirier.booking_system.booking.api.CurrentUserBookings;
import com.xopoirier.booking_system.security.api.CurrentUserProvider;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;
import com.xopoirier.booking_system.ticket.api.TicketStatus;
import com.xopoirier.booking_system.ticket.internal.entities.Ticket;
import com.xopoirier.booking_system.ticket.internal.repositories.TicketRepository;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;
    private final CurrentUserProvider currentUserProvider;
    private final BookingUserInfo bookingUserInfo;
    private final CurrentUserBookings currentUserBookings;

    public TicketService(TicketRepository ticketRepository, CurrentUserProvider currentUserProvider, BookingUserInfo bookingUserInfo, CurrentUserBookings currentUserBookings) {
        this.ticketRepository = ticketRepository;
        this.currentUserProvider = currentUserProvider;
        this.bookingUserInfo = bookingUserInfo;
        this.currentUserBookings = currentUserBookings;
    }

    public List<Ticket> getPurchaseHistory(){
        Long currentUserId = currentUserProvider.getCurrentUserId();
        List<BookingDto> currentBookings = currentUserBookings.getBookingsOfUser(currentUserId);
        List<Long> bookingIds = currentBookings.stream().map(BookingDto::bookingId).toList();
        return ticketRepository.findByStatusAndBookingIdIn(TicketStatus.PAST, bookingIds);
    }

    public List<Ticket> getUpcomingTickets(){
        Long currentUserId = currentUserProvider.getCurrentUserId();
        List<BookingDto> currentBookings = currentUserBookings.getBookingsOfUser(currentUserId);
        List<Long> bookingIds = currentBookings.stream().map(BookingDto::bookingId).toList();
        return ticketRepository.findByStatusAndBookingIdIn(TicketStatus.UPCOMING, bookingIds);
    }

    public Ticket getTicketById(Long ticketId){
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(() -> new NotFoundException("ticket not found with id: " + ticketId));
        checkBookingOwnership(ticket);
        return ticket;
    }

    public List<Ticket> getAllTickets(){
        if (!currentUserProvider.isCurrentUserAdmin()){
            throw new AccessDeniedException("You are not allowed to access this booking.");
        }
        return ticketRepository.findAll();
    }


    private void checkBookingOwnership(Ticket ticket){
        if (currentUserProvider.isCurrentUserAdmin()){
            return;
        }

        Long currentUserId = currentUserProvider.getCurrentUserId();

        if (!Objects.equals(currentUserId, bookingUserInfo.getUserId(ticket.getBookingId()))){
            throw new AccessDeniedException(
                "You are not allowed to access this booking."
            );
        }
    }
}
