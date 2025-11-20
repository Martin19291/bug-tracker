package com.bugtracker.repository;

import com.bugtracker.model.Ticket;
import com.bugtracker.model.TicketStatus;
import com.bugtracker.model.TicketPriority;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByStatus(TicketStatus status);
    List<Ticket> findByPriority(TicketPriority priority);
    long countByStatus(TicketStatus status);
}
