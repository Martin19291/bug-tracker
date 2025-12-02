package com.bugtracker.service;

import com.bugtracker.model.Ticket;
import com.bugtracker.model.TicketPriority;
import com.bugtracker.model.TicketStatus;
import com.bugtracker.model.User;
import com.bugtracker.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }

    public Ticket createTicket(Ticket ticket) {
        ticket.setStatus(TicketStatus.OPEN);
        return ticketRepository.save(ticket);
    }

    public Ticket updateTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    public void updateStatus(Long ticketId, TicketStatus newStatus) {
        Optional<Ticket> ticketOpt = ticketRepository.findById(ticketId);
        if (ticketOpt.isPresent()) {
            Ticket ticket = ticketOpt.get();
            ticket.setStatus(newStatus);
            ticketRepository.save(ticket);
        }
    }

    public void assignTicket(Long ticketId, User assignee) {
        Optional<Ticket> ticketOpt = ticketRepository.findById(ticketId);
        if (ticketOpt.isPresent()) {
            Ticket ticket = ticketOpt.get();
            ticket.setAssignee(assignee);
            ticketRepository.save(ticket);
        }
    }

    public List<Ticket> getTicketsByStatus(TicketStatus status) {
        return ticketRepository.findByStatus(status);
    }

    public long countByStatus(TicketStatus status) {
        return ticketRepository.countByStatus(status);
    }

    public long getTotalCount() {
        return ticketRepository.count();
    }

    public List<Ticket> getFilteredTickets(TicketStatus status, TicketPriority priority, String search) {
        if (status == null && priority == null && (search == null || search.isEmpty())) {
            return ticketRepository.findAll();
        }
        String searchTerm = (search != null && !search.isEmpty()) ? search : null;
        return ticketRepository.findFiltered(status, priority, searchTerm);
    }
}
