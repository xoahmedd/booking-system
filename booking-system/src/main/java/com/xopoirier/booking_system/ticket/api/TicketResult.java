package com.xopoirier.booking_system.ticket.api;

public record TicketResult (
    String qrCode,
    TicketStatus status
) {}
