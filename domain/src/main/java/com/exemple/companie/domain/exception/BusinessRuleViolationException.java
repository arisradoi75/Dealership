package com.exemple.companie.domain.exception;

// Datele trimise încalcă o regulă de business (devine 400).
public class BusinessRuleViolationException extends DomainException {

    public BusinessRuleViolationException(String message) {
        super(message);
    }
}
