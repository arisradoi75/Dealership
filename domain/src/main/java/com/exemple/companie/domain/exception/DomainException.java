package com.exemple.companie.domain.exception;

// Baza tuturor erorilor de business. Domeniul nu știe de HTTP: stratul web decide ce cod HTTP primește fiecare.
public abstract class DomainException extends RuntimeException {

    protected DomainException(String message) {
        super(message);
    }
}
