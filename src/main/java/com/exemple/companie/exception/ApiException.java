package com.exemple.companie.exception;

import org.springframework.http.HttpStatus;

// Eroare de business care are un status HTTP asociat.
public class ApiException extends RuntimeException {

    private final HttpStatus status;

    public ApiException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
