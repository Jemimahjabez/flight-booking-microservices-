package com.flight.booking.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.flight.booking.entity.Booking;
import com.flight.booking.repository.BookingRepository;
import com.flight.booking.exception.BookingNotFoundException;

@Service
public class BookingService {

    @Autowired
    private BookingRepository repository;

    public Booking createBooking(Booking booking) {
        booking.setStatus("BOOKED");
        return repository.save(booking);
    }

    public Booking getBooking(Long id) {
    	return repository.findById(id)
    	        .orElseThrow(() -> new BookingNotFoundException("Booking not found with id: " + id));
    }

    public Booking updateCheckIn(Long id) {
        Booking booking = getBooking(id);
        booking.setStatus("CHECKED_IN");
        return repository.save(booking);
    }
}