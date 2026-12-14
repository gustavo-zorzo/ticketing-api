package com.xzcoding.ticketing_api.common;

import org.springframework.validation.FieldError;

public record ArgumentNotValidResponse(
        String field,
        String message
) {
    public static ArgumentNotValidResponse from(FieldError error) {
        return new ArgumentNotValidResponse(error.getField(), error.getDefaultMessage());
    }
}
