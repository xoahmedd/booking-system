package com.xopoirier.booking_system.ticket.internal.services;

import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.event.api.EventDate;
import com.xopoirier.booking_system.ticket.api.TicketStatus;
import com.xopoirier.booking_system.ticket.internal.entities.Ticket;
import com.xopoirier.booking_system.ticket.internal.repositories.TicketRepository;

import jakarta.transaction.Transactional;

@Service
public class TicketStatusChange {
    private final TicketRepository ticketRepository;
    private final EventDate eventDate;
    public TicketStatusChange(TicketRepository ticketRepository, EventDate eventDate) {
        this.ticketRepository=ticketRepository;
        this.eventDate=eventDate;
    }

    @Transactional
    public void changeStatus(){
        List<Ticket> tickets = ticketRepository.findAll();
        for (Ticket ticket : tickets){
            if (Instant.now().isAfter(eventDate.getEventDateByTicketTierId(ticket.getTicketTierId()))){
                ticket.setStatus(TicketStatus.PAST);
            }
        }
    }
}
