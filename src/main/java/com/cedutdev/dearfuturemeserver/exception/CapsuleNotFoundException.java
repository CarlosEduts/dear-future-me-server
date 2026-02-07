package com.cedutdev.dearfuturemeserver.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CapsuleNotFoundException extends RuntimeException {
    public CapsuleNotFoundException(String message) {
        super(message);
    }
}
