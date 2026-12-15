package com.exemple.companie.domain.exception;

// Identitatea nu a putut fi dovedită (devine 401).
public class UnauthorizedException extends DomainException {

    public UnauthorizedException(String message) {
        super(message);
    }
}
