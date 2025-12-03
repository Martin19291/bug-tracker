package com.bugtracker.controller;

import com.bugtracker.model.*;
import com.bugtracker.service.TicketService;
import com.bugtracker.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String listTickets(@RequestParam(required = false) TicketStatus status,
                              @RequestParam(required = false) TicketPriority priority,
                              @RequestParam(required = false) String search,
                              Model model) {
        model.addAttribute("tickets", ticketService.getFilteredTickets(status, priority, search));
        model.addAttribute("statuses", TicketStatus.values());
        model.addAttribute("priorities", TicketPriority.values());
        model.addAttribute("selectedStatus", status);
        model.addAttribute("selectedPriority", priority);
        model.addAttribute("search", search);
        return "tickets/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("ticket", new Ticket());
        model.addAttribute("priorities", TicketPriority.values());
        model.addAttribute("types", TicketType.values());
        return "tickets/create";
    }

    @PostMapping("/create")
    public String createTicket(@Valid @ModelAttribute Ticket ticket,
                               BindingResult result,
                               Model model,
                               java.security.Principal principal) {
        if (result.hasErrors()) {
            model.addAttribute("priorities", TicketPriority.values());
            model.addAttribute("types", TicketType.values());
            return "tickets/create";
        }
        if (principal != null) {
            userService.getUserByUsername(principal.getName()).ifPresent(ticket::setReporter);
        }
        ticketService.createTicket(ticket);
        return "redirect:/tickets";
    }

    @GetMapping("/{id}")
    public String ticketDetail(@PathVariable Long id, Model model) {
        Ticket ticket = ticketService.getTicketById(id).orElse(null);
        if (ticket == null) {
            return "redirect:/tickets";
        }
        model.addAttribute("ticket", ticket);
        model.addAttribute("statuses", TicketStatus.values());
        model.addAttribute("users", userService.getAllUsers());
        return "tickets/detail";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam TicketStatus status) {
        ticketService.updateStatus(id, status);
        return "redirect:/tickets/" + id;
    }

    @PostMapping("/{id}/assign")
    public String assignTicket(@PathVariable Long id, @RequestParam Long assigneeId) {
        User assignee = userService.getUserById(assigneeId).orElse(null);
        ticketService.assignTicket(id, assignee);
        return "redirect:/tickets/" + id;
    }
}
