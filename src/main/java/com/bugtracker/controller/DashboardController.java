package com.bugtracker.controller;

import com.bugtracker.model.TicketPriority;
import com.bugtracker.model.TicketStatus;
import com.bugtracker.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private TicketService ticketService;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("totalTickets", ticketService.getTotalCount());
        model.addAttribute("openCount", ticketService.countByStatus(TicketStatus.OPEN));
        model.addAttribute("inProgressCount", ticketService.countByStatus(TicketStatus.IN_PROGRESS));
        model.addAttribute("resolvedCount", ticketService.countByStatus(TicketStatus.RESOLVED));
        model.addAttribute("closedCount", ticketService.countByStatus(TicketStatus.CLOSED));
        model.addAttribute("recentTickets", ticketService.getAllTickets());
        return "dashboard";
    }
}
