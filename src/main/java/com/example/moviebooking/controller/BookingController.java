package com.example.moviebooking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.moviebooking.dto.BookingRequest;
import com.example.moviebooking.service.BookingService;

@RestController
@RequestMapping("/seats")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/lock")
    public String lockSeats(@RequestBody BookingRequest request) {
        bookingService.lockSeats(
                request.getShowId(),
                request.getSeatIds(),
                request.getUserId()
        );
        return "Seats locked successfully";
    }
}
