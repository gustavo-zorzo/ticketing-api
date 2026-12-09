package com.xzcoding.ticketing_api.event;

import com.xzcoding.ticketing_api.event.dto.EventRequest;
import com.xzcoding.ticketing_api.event.dto.EventResponse;
import com.xzcoding.ticketing_api.event.exceptions.EventNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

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

    public List<EventResponse> findAll() {
        List<Event> events = eventRepository.findAll();
        return events.stream().map(event -> new EventResponse(event.getId(), event.getName(), event.getDescription(), event.getVenue(), event.getCity(), event.getStartsAt())).toList();
    }
    
    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
