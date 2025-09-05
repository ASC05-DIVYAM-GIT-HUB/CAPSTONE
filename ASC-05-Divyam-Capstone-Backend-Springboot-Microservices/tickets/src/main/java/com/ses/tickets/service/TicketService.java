package com.ses.tickets.service;

import com.ses.tickets.dto.TicketDTO;

import java.util.List;

public interface TicketService {
    TicketDTO createTicket(TicketDTO ticketDTO);
    TicketDTO getTicketById(String ticketId);
    List<TicketDTO> getAllTickets();
    TicketDTO updateTicket(String ticketId, TicketDTO ticketDTO);
    void deleteTicket(String ticketId);
}
