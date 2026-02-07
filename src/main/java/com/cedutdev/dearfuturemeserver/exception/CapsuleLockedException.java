package com.cedutdev.dearfuturemeserver.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.FORBIDDEN)
public class CapsuleLockedException extends RuntimeException {
    public CapsuleLockedException(String message) {
        super(message);
    }
}
