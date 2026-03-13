package com.example.booking.controller;

import com.example.booking.model.Booking;
import com.example.booking.model.BookingRequest;
import com.example.booking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        List<Booking> bookings = bookingService.getAllBookings();
        return ResponseEntity.ok(bookings);
    }


    @PostMapping
    public ResponseEntity<List<Booking>> createBookings(@Valid @RequestBody List<BookingRequest> bookingRequests) {
        List<Booking> createdBookings = bookingService.createBookings(bookingRequests);
        return ResponseEntity.status(HttpStatus.OK).body(createdBookings);
    }
}