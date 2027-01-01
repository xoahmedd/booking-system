package com.xopoirier.booking_system.event.api;

import java.time.Instant;

public interface EventDate {
    Instant getEventDate(Long eventId);
    Instant getEventDateByTicketTierId(Long ticketTierId);
}
