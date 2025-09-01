package com.moveinsync.assignment.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookingRequest(
        @NotNull Long tripId,
        @NotBlank String passengerName,
        @Email String passengerEmail
) {}
