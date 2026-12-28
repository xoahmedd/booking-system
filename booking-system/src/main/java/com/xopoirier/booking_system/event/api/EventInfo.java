package com.xopoirier.booking_system.event.api;

import java.math.BigDecimal;

public interface EventInfo {
    BigDecimal ticketTierPrice(Long ticketTierId);
    Boolean isEventAvailable(Long EventId);
    Boolean isTicketTierValid(Long ticketTierId);
}
