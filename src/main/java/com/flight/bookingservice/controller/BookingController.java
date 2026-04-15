package com.flight.bookingservice.controller;

import com.flight.bookingservice.entity.Booking;
import com.flight.bookingservice.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingRepository bookingRepository;

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @PostMapping("/test")
    public Booking testSave(@RequestBody Booking booking) {
        return bookingRepository.save(booking);
    }
}
