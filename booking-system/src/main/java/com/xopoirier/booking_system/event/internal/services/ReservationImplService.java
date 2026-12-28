package com.xopoirier.booking_system.event.internal.services;

import org.springframework.stereotype.Service;

import com.xopoirier.booking_system.event.api.ReservationService;
import com.xopoirier.booking_system.event.internal.entities.TicketTier;
import com.xopoirier.booking_system.event.internal.repositories.TicketTierRepository;
import com.xopoirier.booking_system.shared.exceptions.BadRequestException;
import com.xopoirier.booking_system.shared.exceptions.NotFoundException;

import jakarta.transaction.Transactional;

@Service
public class ReservationImplService implements ReservationService{

    final private TicketTierRepository ticketTierRepository;
    public ReservationImplService(TicketTierRepository ticketTierRepository) {
        this.ticketTierRepository=ticketTierRepository;
    }

    @Override
    @Transactional
    public void reserveTickets(Long ticketTierId, int quantity) {
        if (quantity <= 0) {
            throw new BadRequestException("Quantity must be greater than zero");
        }

        TicketTier ticketTier = ticketTierRepository.findById(ticketTierId).orElseThrow(() -> new NotFoundException("ticket tier is not found of id: " + ticketTierId));
        
        if (quantity>(ticketTier.getCapacity()-ticketTier.getSoldQuantity()-ticketTier.getReservedQuantity())){
            throw new BadRequestException("required tickets are above available seats");
        }
        
        ticketTier.setReservedQuantity(ticketTier.getReservedQuantity()+quantity);
    }
    
    @Override
    @Transactional
    public void confirmTickets(Long ticketTierId, int quantity) {
        if (quantity <= 0) {
            throw new BadRequestException("Quantity must be greater than zero");
        }

        TicketTier ticketTier = ticketTierRepository.findById(ticketTierId).orElseThrow(() -> new NotFoundException("ticket tier is not found of id: " + ticketTierId));

        if (quantity>ticketTier.getReservedQuantity()){
            throw new BadRequestException("more tickets than reserved");
        }

        ticketTier.setSoldQuantity(ticketTier.getSoldQuantity()+quantity);
        ticketTier.setReservedQuantity(ticketTier.getReservedQuantity()-quantity);
    }

    @Override
    @Transactional
    public void cancelTickets(Long ticketTierId, int quantity) {
        if (quantity <= 0) {
            throw new BadRequestException("Quantity must be greater than zero");
        }

        TicketTier ticketTier = ticketTierRepository.findById(ticketTierId).orElseThrow(() -> new NotFoundException("ticket tier is not found of id: " + ticketTierId));

        if (quantity>ticketTier.getReservedQuantity()){
            throw new BadRequestException("more tickets than reserved");
        }

        ticketTier.setReservedQuantity(ticketTier.getReservedQuantity()-quantity);
    
    }
}
