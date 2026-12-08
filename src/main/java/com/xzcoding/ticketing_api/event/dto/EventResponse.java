package com.xzcoding.ticketing_api.event.dto;

import java.time.Instant;
import java.util.UUID;

import com.xzcoding.ticketing_api.event.Event;

public record EventResponse(
        UUID id,
        String name,
        String description,
        String venue,
        String city,
        Instant startsAt) {

    public static EventResponse from(Event event) {
        return new EventResponse(event.getId(), event.getName(), event.getDescription(), event.getVenue(),
                event.getCity(), event.getStartsAt());
    }
}