package com.xzcoding.ticketing_api.event;

import org.springframework.stereotype.Service;

import com.xzcoding.ticketing_api.event.dto.EventRequest;
import com.xzcoding.ticketing_api.event.dto.EventResponse;

@Service
public class EventService {

    public EventResponse create(EventRequest request) {
        var event = new Event(request.name().trim(), blankToNull(request.description()), request.venue(),
                request.city(), request.startsAt());
        return EventResponse.from(event);
    }

    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
