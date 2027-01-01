package com.xopoirier.booking_system.ticket.internal.services;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xopoirier.booking_system.booking.api.BookingConfirmedEvent;
import com.xopoirier.booking_system.event.api.EventDate;
import com.xopoirier.booking_system.event.api.EventDef;
import com.xopoirier.booking_system.shared.exceptions.BadRequestException;
import com.xopoirier.booking_system.ticket.api.TicketCreation;
import com.xopoirier.booking_system.ticket.api.TicketResult;
import com.xopoirier.booking_system.ticket.api.TicketStatus;
import com.xopoirier.booking_system.ticket.internal.entities.Ticket;
import com.xopoirier.booking_system.ticket.internal.repositories.TicketRepository;

@Service
public class TicketCreationService implements TicketCreation {
    private final TicketRepository ticketRepository;
    private final EventDate eventDate;
    private final EventDef eventDef;

    public TicketCreationService(TicketRepository ticketRepository, EventDate eventDate, EventDef eventDef) {
        this.ticketRepository = ticketRepository;
        this.eventDate = eventDate;
        this.eventDef = eventDef;
    }

    @ApplicationModuleListener
    public void onBookingConfirmed(BookingConfirmedEvent event) {
        for (BookingConfirmedEvent.Item item : event.items()) {
            createTickets(event.bookingId(), item.ticketTierId(), item.quantity());
        }
    }

    @Transactional
    @Override
    public List<TicketResult> createTickets(Long bookingId, Long ticketTierId, int quantity) {
        if (quantity <= 0) {
            throw new BadRequestException("Ticket quantity must be positive");
        }

        Long eventId = eventDef.getEventIdByTicketTierId(ticketTierId);
        if (Instant.now().isAfter(eventDate.getEventDate(eventId))) {
            throw new BadRequestException("can't create ticket for past events");
        }

        Instant now = Instant.now();
        List<Ticket> tickets = new ArrayList<>(quantity);
        for (int i = 0; i < quantity; i++) {
            Ticket ticket = new Ticket();
            ticket.setBookingId(bookingId);
            ticket.setTicketTierId(ticketTierId);
            ticket.setQrCodeToken(UUID.randomUUID().toString());
            ticket.setStatus(TicketStatus.UPCOMING);
            ticket.setIssuedAt(now);
            tickets.add(ticket);
        }

        List<Ticket> savedTickets = ticketRepository.saveAll(tickets);
        return savedTickets.stream()
            .map(ticket -> new TicketResult(ticket.getQrCodeToken(), ticket.getStatus()))
            .toList();
    }
}
