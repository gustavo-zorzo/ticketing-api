package com.xzcoding.ticketing_api.event.exceptions;

import com.xzcoding.ticketing_api.common.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.UUID;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class EventNotFoundException extends NotFoundException {
    public EventNotFoundException(UUID id) {
        super("Event %s not found".formatted(id));
    }

}
