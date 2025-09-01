package com.moveinsync.assignment.service;

import com.moveinsync.assignment.entity.Booking;
import com.moveinsync.assignment.entity.Trip;
import com.moveinsync.assignment.repository.BookingRepository;
import com.moveinsync.assignment.repository.TripRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final TripRepository tripRepository;

    @PersistenceContext
    private EntityManager em;

    public BookingService(BookingRepository bookingRepository, TripRepository tripRepository) {
        this.bookingRepository = bookingRepository;
        this.tripRepository = tripRepository;
    }

    @Transactional
    public Booking createBooking(Long tripId, String name, String email) {
        // Lock the trip row to prevent race conditions
        Trip trip = em.find(Trip.class, tripId, LockModeType.PESSIMISTIC_WRITE);
        if (trip == null) {
            throw new IllegalArgumentException("Trip not found: " + tripId);
        }
        if (trip.getSeatsBooked() >= trip.getCapacity()) {
            throw new IllegalStateException("Trip is full");
        }

        // compute the smallest available seat number
        Set<Integer> taken = new HashSet<>(bookingRepository.findByTripId(tripId).stream()
                .map(Booking::getSeatNumber).collect(Collectors.toSet()));
        int seat = 1;
        while (taken.contains(seat)) seat++;

        if (seat > trip.getCapacity()) {
            throw new IllegalStateException("No seats available");
        }

        Booking booking = new Booking(trip, name, email, seat);
        try {
            booking = bookingRepository.saveAndFlush(booking);
            trip.setSeatsBooked(trip.getSeatsBooked() + 1);
            tripRepository.save(trip);
        } catch (DataIntegrityViolationException ex) {
            throw new IllegalStateException("Duplicate booking or seat conflict", ex);
        }
        return booking;
    }

    public List<Booking> getBookingsByTrip(Long tripId) {
        return bookingRepository.findByTripId(tripId);
    }

    public List<Booking> getBookingsByEmail(String email) {
        return bookingRepository.findByPassengerEmail(email);
    }

    public void cancel(Long bookingId) {
        bookingRepository.deleteById(bookingId);
    }
}
