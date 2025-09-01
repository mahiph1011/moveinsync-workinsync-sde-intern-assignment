package com.moveinsync.assignment.controller;

import com.moveinsync.assignment.dto.BookingRequest;
import com.moveinsync.assignment.entity.Booking;
import com.moveinsync.assignment.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) { this.bookingService = bookingService; }

    @PostMapping
    public ResponseEntity<Booking> create(@Valid @RequestBody BookingRequest req) {
        Booking b = bookingService.createBooking(req.tripId(), req.passengerName(), req.passengerEmail());
        return ResponseEntity.ok(b);
    }

    @GetMapping
    public List<Booking> list(@RequestParam(required = false) Long tripId,
                              @RequestParam(required = false) String email) {
        if (tripId != null) return bookingService.getBookingsByTrip(tripId);
        if (email != null) return bookingService.getBookingsByEmail(email);
        return bookingService.getBookingsByEmail("nobody@example.com"); // empty
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        bookingService.cancel(id);
        return ResponseEntity.noContent().build();
    }
}
