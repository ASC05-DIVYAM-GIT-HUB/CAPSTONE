package com.ses.tickets.service;

import com.ses.tickets.dto.TicketDTO;
import com.ses.tickets.entity.Ticket;
import com.ses.tickets.exception.MatchNotFoundException;
import com.ses.tickets.exception.TicketNotFoundException;
import com.ses.tickets.repository.TicketRepository;
import com.ses.tickets.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TicketServiceImpl implements TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private RestTemplate restTemplate;

    private static final String MATCH_SERVICE_URL = "http://matches/matches/";

    @Override
    public TicketDTO createTicket(TicketDTO ticketDTO) {
        Boolean matchExists = restTemplate.getForObject(
                MATCH_SERVICE_URL + ticketDTO.getMatchId() + "/exists", Boolean.class);

        if (matchExists == null || !matchExists) {
            throw new MatchNotFoundException("Match with ID " + ticketDTO.getMatchId() + " not found");
        }

        Ticket ticket = mapToEntity(ticketDTO);
        ticket.setTicketId("C" + String.format("%04d", UUID.randomUUID().hashCode() & 0xffff));

        Ticket savedTicket = ticketRepository.save(ticket);
        return mapToDTO(savedTicket);
    }

    @Override
    public TicketDTO getTicketById(String ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new TicketNotFoundException("Ticket with ID " + ticketId + " not found"));
        return mapToDTO(ticket);
    }

    @Override
    public List<TicketDTO> getAllTickets() {
        return ticketRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TicketDTO updateTicket(String ticketId, TicketDTO ticketDTO) {
        Ticket existing = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new TicketNotFoundException("Ticket with ID " + ticketId + " not found"));

        existing.setSeatNumber(ticketDTO.getSeatNumber());
        existing.setPrice(ticketDTO.getPrice());
        existing.setStatus(ticketDTO.getStatus());

        Ticket updated = ticketRepository.save(existing);
        return mapToDTO(updated);
    }

    @Override
    public void deleteTicket(String ticketId) {
        Ticket existing = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new TicketNotFoundException("Ticket with ID " + ticketId + " not found"));
        ticketRepository.delete(existing);
    }

    // ✅ Mapper methods
    private Ticket mapToEntity(TicketDTO dto) {
        Ticket ticket = new Ticket();
        ticket.setMatchId(dto.getMatchId());
        ticket.setSeatNumber(dto.getSeatNumber());
        ticket.setPrice(dto.getPrice());
        ticket.setStatus(dto.getStatus());
        return ticket;
    }

    private TicketDTO mapToDTO(Ticket ticket) {
        TicketDTO dto = new TicketDTO();
        dto.setTicketId(ticket.getTicketId());
        dto.setMatchId(ticket.getMatchId());
        dto.setSeatNumber(ticket.getSeatNumber());
        dto.setPrice(ticket.getPrice());
        dto.setStatus(ticket.getStatus());
        return dto;
    }
}
