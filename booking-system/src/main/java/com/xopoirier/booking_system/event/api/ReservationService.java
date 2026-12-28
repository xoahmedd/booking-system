package com.xopoirier.booking_system.event.api;

public interface ReservationService {
    void reserveTickets(Long ticketTierId, int quantity);
    void confirmTickets(Long ticketTierId, int quantity);
    void cancelTickets(Long ticketTierId, int quantity);
}
