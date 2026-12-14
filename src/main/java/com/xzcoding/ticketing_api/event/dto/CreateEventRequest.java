package com.xzcoding.ticketing_api.event.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record CreateEventRequest(
        @NotBlank @Size(max = 120) String name,
        @Size(max = 2000) String description,
        @NotBlank @Size(max = 120) String venue,
        @NotBlank @Size(max = 120) String city,
        @NotNull @FutureOrPresent Instant startsAt) {
}