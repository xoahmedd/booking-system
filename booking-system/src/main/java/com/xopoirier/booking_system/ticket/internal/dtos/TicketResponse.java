package com.xopoirier.booking_system.ticket.internal.dtos;

import java.time.Instant;

import com.xopoirier.booking_system.ticket.api.TicketStatus;

public record TicketResponse(
    Long ticketID,
    Long bookingId,
    Long ticketTierId,
    String qrCodeToken,
    TicketStatus status,
    Instant issuedAt
) {}
