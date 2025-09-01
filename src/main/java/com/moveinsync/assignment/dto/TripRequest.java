package com.moveinsync.assignment.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record TripRequest(
        @NotNull Long routeId,
        @NotNull @FutureOrPresent LocalDateTime departureTime,
        @Min(1) int capacity
) {}
