package com.xzcoding.ticketing_api.event.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class PastEventException extends RuntimeException {
    public PastEventException() {
        super("Event can not be created with a starting date on the past");
    }
}
