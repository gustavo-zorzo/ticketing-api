package com.xzcoding.ticketing_api.event.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record UpdateEventRequest(
        @Size(max = 120) String name,
        @Size(max = 2000) String description,
        @Size(max = 120) String venue,
        @Size(max = 120) String city,
        @FutureOrPresent Instant startsAt) {
}