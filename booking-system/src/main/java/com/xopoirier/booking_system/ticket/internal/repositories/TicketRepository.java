package com.xopoirier.booking_system.ticket.internal.repositories;

import java.util.Collection;
import java.util.List;

import com.xopoirier.booking_system.shared.BaseRepo;
import com.xopoirier.booking_system.ticket.api.TicketStatus;
import com.xopoirier.booking_system.ticket.internal.entities.Ticket;


public interface TicketRepository extends BaseRepo<Ticket, Long> {
    List<Ticket> findByStatusAndBookingIdIn(TicketStatus status, Collection<Long> bookingId);
}
