package com.bugtracker.config;

import com.bugtracker.model.*;
import com.bugtracker.repository.TicketRepository;
import com.bugtracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }

        // create sample users
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setEmail("admin@bugtracker.com");
        userRepository.save(admin);

        User dev = new User();
        dev.setUsername("developer");
        dev.setPassword(passwordEncoder.encode("dev123"));
        dev.setEmail("dev@bugtracker.com");
        userRepository.save(dev);

        // create sample tickets
        Ticket t1 = new Ticket();
        t1.setTitle("Login page not loading on Firefox");
        t1.setDescription("The login page shows a blank screen when opened in Firefox 120+. Works fine in Chrome.");
        t1.setPriority(TicketPriority.HIGH);
        t1.setType(TicketType.BUG);
        t1.setReporter(admin);
        t1.setAssignee(dev);
        ticketRepository.save(t1);

        Ticket t2 = new Ticket();
        t2.setTitle("Add export to CSV feature");
        t2.setDescription("Users want to export the ticket list as CSV for reporting.");
        t2.setPriority(TicketPriority.MEDIUM);
        t2.setType(TicketType.FEATURE);
        t2.setReporter(admin);
        ticketRepository.save(t2);

        Ticket t3 = new Ticket();
        t3.setTitle("Fix email validation on registration");
        t3.setDescription("Registration form accepts invalid emails like test@ without domain.");
        t3.setStatus(TicketStatus.IN_PROGRESS);
        t3.setPriority(TicketPriority.MEDIUM);
        t3.setType(TicketType.BUG);
        t3.setReporter(dev);
        t3.setAssignee(dev);
        ticketRepository.save(t3);

        Ticket t4 = new Ticket();
        t4.setTitle("Application crashes on empty description");
        t4.setDescription("Creating a ticket with no description throws a 500 error.");
        t4.setPriority(TicketPriority.CRITICAL);
        t4.setType(TicketType.BUG);
        t4.setReporter(dev);
        t4.setAssignee(admin);
        ticketRepository.save(t4);
    }
}
