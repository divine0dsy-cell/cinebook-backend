package com.MovieTicket.Booking.repository;

import com.MovieTicket.Booking.entity.MovieTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<MovieTicket, Integer> {

    List<MovieTicket> findByCustomerNameContainingIgnoreCase(String customerName);
    List<MovieTicket>findByEmail(String email);
}