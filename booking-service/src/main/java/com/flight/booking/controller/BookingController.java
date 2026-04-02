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
        return service.createBooking(booking);
    }

    @GetMapping("/{id}")
    public Booking get(@PathVariable Long id) {
        return service.getBooking(id);
    }

    @PutMapping("/checkin/{id}")
    public Booking checkIn(@PathVariable Long id) {
        return service.updateCheckIn(id);
    }
}