package com.moveinsync.assignment.controller;

import com.moveinsync.assignment.dto.TripRequest;
import com.moveinsync.assignment.entity.Trip;
import com.moveinsync.assignment.service.TripService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/trips")
public class TripController {
    private final TripService tripService;
    public TripController(TripService tripService) { this.tripService = tripService; }

    @PostMapping
    public ResponseEntity<Trip> create(@Valid @RequestBody TripRequest req) {
        Trip t = tripService.create(req.routeId(), req.departureTime(), req.capacity());
        return ResponseEntity.ok(t);
    }

    @GetMapping
    public List<Trip> list(@RequestParam(required = false) Long routeId,
                           @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        if (routeId != null && date != null) {
            return tripService.findByRouteAndDate(routeId, date);
        }
        return tripService.all();
    }
}
