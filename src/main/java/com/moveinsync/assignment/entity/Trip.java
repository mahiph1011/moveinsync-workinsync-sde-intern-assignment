package com.moveinsync.assignment.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(indexes = {@Index(columnList = "departureTime")})
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Route route;

    @NotNull
    @FutureOrPresent
    private LocalDateTime departureTime;

    @Min(1)
    private int capacity;

    private int seatsBooked;

    @Version
    private Long version; // optimistic locking

    public Trip() {}

    public Trip(Route route, LocalDateTime departureTime, int capacity) {
        this.route = route;
        this.departureTime = departureTime;
        this.capacity = capacity;
        this.seatsBooked = 0;
    }

    public Long getId() { return id; }
    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getSeatsBooked() { return seatsBooked; }
    public void setSeatsBooked(int seatsBooked) { this.seatsBooked = seatsBooked; }
}
