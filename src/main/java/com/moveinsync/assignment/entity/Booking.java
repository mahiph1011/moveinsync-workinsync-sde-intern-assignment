package com.moveinsync.assignment.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(uniqueConstraints = {
    @UniqueConstraint(name="unique_trip_seat", columnNames = {"trip_id", "seatNumber"}),
    @UniqueConstraint(name="unique_trip_email", columnNames = {"trip_id", "passengerEmail"})
})
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Trip trip;

    @NotBlank
    private String passengerName;

    @Email
    private String passengerEmail;

    private int seatNumber;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Booking() {}

    public Booking(Trip trip, String passengerName, String passengerEmail, int seatNumber) {
        this.trip = trip;
        this.passengerName = passengerName;
        this.passengerEmail = passengerEmail;
        this.seatNumber = seatNumber;
    }

    public Long getId() { return id; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public String getPassengerEmail() { return passengerEmail; }
    public void setPassengerEmail(String passengerEmail) { this.passengerEmail = passengerEmail; }
    public int getSeatNumber() { return seatNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
