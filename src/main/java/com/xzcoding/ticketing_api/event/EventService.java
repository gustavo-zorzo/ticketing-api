package com.xzcoding.ticketing_api.event;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.xzcoding.ticketing_api.event.dto.EventRequest;
import com.xzcoding.ticketing_api.event.dto.EventResponse;
import com.xzcoding.ticketing_api.event.exceptions.EventNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    public EventResponse create(EventRequest request) {
        var event = new Event(request.name().trim(), blankToNull(request.description()), request.venue(),
                request.city(), request.startsAt());
        eventRepository.save(event);
        return EventResponse.from(event);
    }

    public EventResponse findById(UUID id) {
        Event event = eventRepository.findById(id).orElseThrow(() -> new EventNotFoundException(id));
        return EventResponse.from(event);
    }

    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
