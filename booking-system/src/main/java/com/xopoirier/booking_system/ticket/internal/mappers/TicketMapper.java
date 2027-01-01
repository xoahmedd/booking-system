package com.xopoirier.booking_system.ticket.internal.mappers;

import org.mapstruct.Mapper;

import com.xopoirier.booking_system.ticket.internal.dtos.TicketResponse;
import com.xopoirier.booking_system.ticket.internal.entities.Ticket;

@Mapper(componentModel="spring")
public interface TicketMapper {
    TicketResponse toTicketResponse(Ticket ticket);
}
