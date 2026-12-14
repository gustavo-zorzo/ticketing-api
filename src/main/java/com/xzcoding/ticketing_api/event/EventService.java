package com.xzcoding.ticketing_api.event;

import com.xzcoding.ticketing_api.event.dto.CreateEventRequest;
import com.xzcoding.ticketing_api.event.dto.EventResponse;
import com.xzcoding.ticketing_api.event.dto.UpdateEventRequest;
import com.xzcoding.ticketing_api.event.exceptions.EventNotFoundException;
import com.xzcoding.ticketing_api.event.exceptions.PastEventException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    public EventResponse create(CreateEventRequest request) {
        Instant now = Instant.now();
        if (now.isAfter(request.startsAt())) {
            throw new PastEventException();
        }
        Event event = new Event(request.name().trim(), blankToNull(request.description()), request.venue(),
                request.city(), request.startsAt());
        eventRepository.save(event);
        return EventResponse.from(event);
    }

    public EventResponse update(UpdateEventRequest request, UUID id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException(id));
        if (request.name() != null)
            event.setName(request.name());
        if (request.description() != null)
            event.setDescription(request.description());
        if (request.venue() != null)
            event.setVenue(request.venue());
        if (request.city() != null)
            event.setCity(request.city());
        if (request.startsAt() != null)
            event.setStartsAt(request.startsAt());
        return EventResponse.from(event);
    }

    public EventResponse findById(UUID id) {
        Event event = eventRepository.findById(id).orElseThrow(() -> new EventNotFoundException(id));
        return EventResponse.from(event);
    }

    public List<EventResponse> findAll() {
        List<Event> events = eventRepository.findAll();
        return events.stream().map(event -> EventResponse.from(event)).toList();
    }


    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
