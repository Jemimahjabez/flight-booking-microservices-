package com.flight.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.flight.booking.entity.Booking;
import com.flight.booking.service.BookingService;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService service;

    @PostMapping
    public Booking create(@Valid @RequestBody Booking booking) {
    	if (!booking.getRole().equals("ROLE_USER")) {
            throw new RuntimeException("Only USER can create booking");
        }

        return service.createBooking(booking);
    }

    @GetMapping("/admin/{id}")
    public Booking getAdmin(@PathVariable Long id, @RequestParam String role) {

        if (!role.equals("ROLE_ADMIN")) {
            throw new RuntimeException("Access denied");
        }

        return service.getBooking(id);
    }

    @PutMapping("/checkin/{id}")
    public Booking checkIn(@PathVariable Long id, @RequestParam String role) {

        if (!role.equals("ROLE_USER")) {
            throw new RuntimeException("Only USER can check-in");
        }

        return service.updateCheckIn(id);
    }
}