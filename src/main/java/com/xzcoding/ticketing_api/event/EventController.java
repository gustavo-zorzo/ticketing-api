package com.xzcoding.ticketing_api.event;

import com.xzcoding.ticketing_api.event.dto.CreateEventRequest;
import com.xzcoding.ticketing_api.event.dto.EventResponse;
import com.xzcoding.ticketing_api.event.dto.UpdateEventRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;

    @PostMapping("/events")
    public ResponseEntity<EventResponse> createEvent(@Valid @RequestBody CreateEventRequest request) {
        EventResponse response = eventService.create(request);
        var location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @PutMapping("/events/{id}")
    public ResponseEntity<EventResponse> updateEvent(@PathVariable UUID id, @Valid @RequestBody UpdateEventRequest request) {
        EventResponse response = eventService.update(request, id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/events/{id}")
    public ResponseEntity<EventResponse> findEventById(@PathVariable UUID id) {
        EventResponse response = eventService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/events")
    public ResponseEntity<List<EventResponse>> findAllEvents() {
        List<EventResponse> response = eventService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
