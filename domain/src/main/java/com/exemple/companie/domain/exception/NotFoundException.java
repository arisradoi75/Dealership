package com.exemple.companie.domain.exception;

// Ceva ce se caută nu există (devine 404).
public class NotFoundException extends DomainException {

    public NotFoundException(String message) {
        super(message);
    }
}
