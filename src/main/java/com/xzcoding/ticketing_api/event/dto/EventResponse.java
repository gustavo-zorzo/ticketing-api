package com.xzcoding.ticketing_api.event.dto;

import com.xzcoding.ticketing_api.event.Event;
import com.xzcoding.ticketing_api.event.EventStatusEnum;

import java.time.Instant;
import java.util.UUID;

public record EventResponse(
        UUID id,
        String name,
        String description,
        String venue,
        String city,
        Instant startsAt,
        EventStatusEnum status,
        Instant createdAt) {

    public static EventResponse from(Event event) {
        return new EventResponse(event.getId(), event.getName(), event.getDescription(), event.getVenue(),
                event.getCity(), event.getStartsAt(), event.getStatus(), event.getCreatedAt());
    }
}