package com.exemple.companie.domain.booking;

import com.exemple.companie.domain.DDD;
import com.exemple.companie.domain.exception.BusinessRuleViolationException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// Value object: nu are identitate, contează doar valorile. Nu poate exista o perioadă invalidă.
@DDD.ValueObject
public record RentalPeriod(LocalDate start, LocalDate end) {

    public RentalPeriod {
        if (!end.isAfter(start)) {
            throw new BusinessRuleViolationException("End date must be after start date");
        }
    }

    public long days() {
        return ChronoUnit.DAYS.between(start, end);
    }
}
