package com.moveinsync.assignment.service;

import com.moveinsync.assignment.entity.Route;
import com.moveinsync.assignment.entity.Trip;
import com.moveinsync.assignment.repository.RouteRepository;
import com.moveinsync.assignment.repository.TripRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class TripService {
    private final TripRepository trips;
    private final RouteRepository routes;

    public TripService(TripRepository trips, RouteRepository routes) {
        this.trips = trips; this.routes = routes;
    }

    public Trip create(Long routeId, LocalDateTime departure, int capacity) {
        Route route = routes.findById(routeId).orElseThrow(() -> new IllegalArgumentException("Route not found: " + routeId));
        Trip t = new Trip(route, departure, capacity);
        return trips.save(t);
    }

    public List<Trip> findByRouteAndDate(Long routeId, LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.atTime(LocalTime.MAX);
        return trips.findByRouteIdAndDepartureTimeBetween(routeId, start, end);
    }

    public List<Trip> all() { return trips.findAll(); }
}
