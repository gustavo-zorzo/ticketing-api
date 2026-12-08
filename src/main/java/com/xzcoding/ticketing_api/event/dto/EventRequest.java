package com.xzcoding.ticketing_api.event.dto;

import java.time.Instant;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EventRequest(
        @NotBlank @Size(max = 120) String name,
        @Size(max = 120) String description,
        @NotBlank @Size(max = 120) String venue,
        @NotBlank @Size(max = 120) String city,
        @NotBlank Instant startsAt) {
}