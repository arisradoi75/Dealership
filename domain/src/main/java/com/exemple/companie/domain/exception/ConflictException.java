package com.exemple.companie.domain.exception;

// Operația nu e permisă în starea curentă (devine 409).
public class ConflictException extends DomainException {

    public ConflictException(String message) {
        super(message);
    }
}
