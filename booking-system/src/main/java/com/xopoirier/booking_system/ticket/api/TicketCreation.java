package com.xopoirier.booking_system.ticket.api;

import java.util.List;

public interface TicketCreation {
    List<TicketResult> createTickets(Long bookingId, Long ticketTierId, int quantity);
}
