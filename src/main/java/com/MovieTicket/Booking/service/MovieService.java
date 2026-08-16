package com.MovieTicket.Booking.service;

import com.MovieTicket.Booking.entity.MovieTicket;
import com.MovieTicket.Booking.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;


    // ==============================
    // BOOK TICKET
    // ==============================

    public MovieTicket bookTicket(MovieTicket movieTicket) {

        return movieRepository.save(movieTicket);
    }


    // ==============================
    // VIEW ALL TICKETS
    // ADMIN
    // ==============================

    public List<MovieTicket> getAllTickets() {

        return movieRepository.findAll();
    }


    // ==============================
    // VIEW TICKETS BY EMAIL
    // CUSTOMER
    // ==============================

    public List<MovieTicket> getBookingsByEmail(
            String email) {

        return movieRepository.findByEmail(email);
    }


    // ==============================
    // SEARCH TICKET BY ID
    // ==============================

    public Optional<MovieTicket> getTicketById(
            int id) {

        return movieRepository.findById(id);
    }


    // ==============================
    // SEARCH BY CUSTOMER NAME
    // ADMIN
    // ==============================

    public List<MovieTicket> searchByCustomerName(
            String customerName) {

        return movieRepository
                .findByCustomerNameContainingIgnoreCase(
                        customerName
                );
    }


    // ==============================
    // UPDATE TICKET
    // ==============================

    public MovieTicket updateTicket(
            int id,
            MovieTicket updatedMovie,
            String requesterEmail,
            String requesterRole) {


        MovieTicket existingMovie =
                movieRepository.findById(id)
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Booking not found"
                                )
                        );


        // ==============================
        // ADMIN CAN UPDATE ANY BOOKING
        // ==============================

        if ("admin".equalsIgnoreCase(requesterRole)) {

            updatedMovie.setId(id);

            return movieRepository.save(
                    updatedMovie
            );
        }


        // ==============================
        // CUSTOMER OWNERSHIP CHECK
        // ==============================

        if (
                requesterEmail == null ||
                        existingMovie.getEmail() == null ||
                        !existingMovie.getEmail()
                                .equalsIgnoreCase(requesterEmail)
        ) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You can update only your own booking"
            );
        }


        // ==============================
        // KEEP ORIGINAL CUSTOMER EMAIL
        // ==============================

        updatedMovie.setId(id);

        updatedMovie.setEmail(
                existingMovie.getEmail()
        );


        return movieRepository.save(
                updatedMovie
        );
    }


    // ==============================
    // DELETE TICKET
    // ==============================

    public String deleteTicket(
            int id,
            String requesterEmail,
            String requesterRole) {


        MovieTicket existingMovie =
                movieRepository.findById(id)
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Booking not found"
                                )
                        );


        // ==============================
        // ADMIN CAN DELETE ANY BOOKING
        // ==============================

        if ("admin".equalsIgnoreCase(requesterRole)) {

            movieRepository.deleteById(id);

            return "Ticket Deleted Successfully!";
        }


        // ==============================
        // CUSTOMER OWNERSHIP CHECK
        // ==============================

        if (
                requesterEmail == null ||
                        existingMovie.getEmail() == null ||
                        !existingMovie.getEmail()
                                .equalsIgnoreCase(requesterEmail)
        ) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You can delete only your own booking"
            );
        }


        // ==============================
        // DELETE OWN BOOKING
        // ==============================

        movieRepository.deleteById(id);

        return "Ticket Deleted Successfully!";
    }
}