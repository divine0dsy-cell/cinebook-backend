package com.MovieTicket.Booking.controller;

import com.MovieTicket.Booking.entity.MovieTicket;
import com.MovieTicket.Booking.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/movies")
@CrossOrigin(origins = {
        "http://localhost:5173",
        "http://localhost:5174"
})
public class MovieController {

    @Autowired
    private MovieService movieService;


    // ==============================
    // BOOK TICKET
    // ==============================

    @PostMapping
    public MovieTicket bookTicket(
            @RequestBody MovieTicket movieTicket) {

        return movieService.bookTicket(
                movieTicket
        );
    }


    // ==============================
    // VIEW ALL TICKETS
    // ADMIN
    // ==============================

    @GetMapping
    public List<MovieTicket> getAllTickets() {

        return movieService.getAllTickets();
    }


    // ==============================
    // VIEW TICKETS BY EMAIL
    // CUSTOMER
    // ==============================

    @GetMapping("/email/{email}")
    public List<MovieTicket> getBookingsByEmail(
            @PathVariable String email) {

        return movieService.getBookingsByEmail(
                email
        );
    }


    // ==============================
    // SEARCH BY CUSTOMER NAME
    // ADMIN
    // ==============================

    @GetMapping("/search")
    public List<MovieTicket> searchByCustomerName(
            @RequestParam String customerName) {

        return movieService.searchByCustomerName(
                customerName
        );
    }


    // ==============================
    // SEARCH TICKET BY ID
    // ==============================

    @GetMapping("/{id}")
    public Optional<MovieTicket> getTicketById(
            @PathVariable int id) {

        return movieService.getTicketById(id);
    }


    // ==============================
    // UPDATE TICKET
    // ==============================

    @PutMapping("/{id}")
    public MovieTicket updateTicket(
            @PathVariable int id,
            @RequestParam(required = false) String email,
            @RequestParam(defaultValue = "customer") String role,
            @RequestBody MovieTicket movieTicket) {

        return movieService.updateTicket(
                id,
                movieTicket,
                email,
                role
        );
    }


    // ==============================
    // DELETE TICKET
    // ==============================

    @DeleteMapping("/{id}")
    public String deleteTicket(
            @PathVariable int id,
            @RequestParam String email,
            @RequestParam(defaultValue = "customer")
            String role) {


        return movieService.deleteTicket(
                id,
                email,
                role
        );
    }
}