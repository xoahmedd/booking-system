package com.xopoirier.booking_system.ticket.internal.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.xopoirier.booking_system.ticket.internal.dtos.TicketResponse;
import com.xopoirier.booking_system.ticket.internal.entities.Ticket;
import com.xopoirier.booking_system.ticket.internal.mappers.TicketMapper;
import com.xopoirier.booking_system.ticket.internal.services.TicketService;



@RestController
@RequestMapping("/tickets")
public class TicketController {
    private final TicketService ticketService;
    private final TicketMapper ticketMapper;
    public TicketController(TicketService ticketService, TicketMapper ticketMapper) {
        this.ticketService=ticketService;
        this.ticketMapper=ticketMapper;
    }

    @GetMapping("/history")
    public ResponseEntity<List<TicketResponse>> getPurchaseHistory(){
        List<Ticket> tickets = ticketService.getPurchaseHistory();
        List<TicketResponse> ticketsResponse = tickets.stream().map(ticketMapper::toTicketResponse).toList();
        return ResponseEntity.ok(ticketsResponse);
    }
    
    @GetMapping("/upcoming")
    public ResponseEntity<List<TicketResponse>> getUpcomingTickets(){
        List<Ticket> tickets = ticketService.getUpcomingTickets();
        List<TicketResponse> ticketsResponse = tickets.stream().map(ticketMapper::toTicketResponse).toList();
        return ResponseEntity.ok(ticketsResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<TicketResponse> getTicketById(@PathVariable Long id) {
        return ResponseEntity.ok(ticketMapper.toTicketResponse(ticketService.getTicketById(id)));
    }
    
    @GetMapping()
    public ResponseEntity<List<TicketResponse>> getAllTickets() {
        return ResponseEntity.ok(ticketService.getAllTickets().stream().map(ticketMapper::toTicketResponse).toList());
    }
    
    
}
