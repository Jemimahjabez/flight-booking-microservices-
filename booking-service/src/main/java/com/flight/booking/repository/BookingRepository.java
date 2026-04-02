package com.flight.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.flight.booking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
	
}