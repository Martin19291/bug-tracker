package com.bugtracker.service;

import com.bugtracker.model.*;
import com.bugtracker.repository.TicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TicketServiceTest {

    @Autowired
    private TicketService ticketService;

    @Autowired
    private TicketRepository ticketRepository;

    @BeforeEach
    void setUp() {
        ticketRepository.deleteAll();
    }

    @Test
    void createTicket_setsStatusToOpen() {
        Ticket ticket = new Ticket();
        ticket.setTitle("Test ticket");
        ticket.setPriority(TicketPriority.MEDIUM);
        ticket.setType(TicketType.BUG);

        Ticket saved = ticketService.createTicket(ticket);

        assertNotNull(saved.getId());
        assertEquals(TicketStatus.OPEN, saved.getStatus());
    }

    @Test
    void getAllTickets_returnsAllTickets() {
        Ticket t1 = new Ticket();
        t1.setTitle("First ticket");
        t1.setPriority(TicketPriority.LOW);
        t1.setType(TicketType.TASK);
        ticketService.createTicket(t1);

        Ticket t2 = new Ticket();
        t2.setTitle("Second ticket");
        t2.setPriority(TicketPriority.HIGH);
        t2.setType(TicketType.BUG);
        ticketService.createTicket(t2);

        assertEquals(2, ticketService.getAllTickets().size());
    }

    @Test
    void updateStatus_changesStatus() {
        Ticket ticket = new Ticket();
        ticket.setTitle("Status test");
        ticket.setPriority(TicketPriority.MEDIUM);
        ticket.setType(TicketType.BUG);
        Ticket saved = ticketService.createTicket(ticket);

        ticketService.updateStatus(saved.getId(), TicketStatus.IN_PROGRESS);

        Ticket updated = ticketService.getTicketById(saved.getId()).get();
        assertEquals(TicketStatus.IN_PROGRESS, updated.getStatus());
    }

    @Test
    void updateStatus_nonExistentTicket_doesNothing() {
        // should not throw exception
        ticketService.updateStatus(999L, TicketStatus.CLOSED);
    }

    @Test
    void countByStatus_returnsCorrectCount() {
        Ticket t1 = new Ticket();
        t1.setTitle("Open ticket");
        t1.setPriority(TicketPriority.LOW);
        t1.setType(TicketType.BUG);
        ticketService.createTicket(t1);

        Ticket t2 = new Ticket();
        t2.setTitle("Another open ticket");
        t2.setPriority(TicketPriority.HIGH);
        t2.setType(TicketType.BUG);
        ticketService.createTicket(t2);

        assertEquals(2, ticketService.countByStatus(TicketStatus.OPEN));
        assertEquals(0, ticketService.countByStatus(TicketStatus.CLOSED));
    }
}
