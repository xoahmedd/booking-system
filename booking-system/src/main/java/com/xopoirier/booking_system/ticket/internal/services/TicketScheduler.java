package com.xopoirier.booking_system.ticket.internal.services;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TicketScheduler {
    private final TicketStatusChange ticketStatusChange;
    public TicketScheduler(TicketStatusChange ticketStatusChange) {
        this.ticketStatusChange=ticketStatusChange;
    }

    @Scheduled(fixedRate = 60000)
    public void changeTicketStatus() {
        ticketStatusChange.changeStatus();;
    }

}
