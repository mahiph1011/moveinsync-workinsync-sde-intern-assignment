package com.moveinsync.assignment.dto;

import jakarta.validation.constraints.NotBlank;

public record RouteRequest(@NotBlank String name, @NotBlank String startPoint, @NotBlank String endPoint) {}
