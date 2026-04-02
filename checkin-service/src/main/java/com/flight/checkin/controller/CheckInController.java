package com.flight.checkin.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/checkin")
public class CheckInController {

    @Autowired
    private RestTemplate restTemplate;

    @PutMapping("/{bookingId}")
    public Object checkIn(@PathVariable Long bookingId) {
    	String url = "http://localhost:8083/booking/checkin/" + bookingId + "?role=ROLE_USER";
    	restTemplate.put(url, null);

        return restTemplate.getForObject(
                "http://localhost:8083/booking/" + bookingId,
                Object.class
        );
    }
}