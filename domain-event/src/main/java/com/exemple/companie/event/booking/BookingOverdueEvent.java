package com.exemple.companie.event.booking;

import com.exemple.companie.event.DomainEvent;
import java.time.LocalDate;

public record BookingOverdueEvent(Long bookingId, Integer renterId, Long carId, LocalDate endDate)
        implements DomainEvent {

    @Override
    public String topic() {
        return "booking.overdue";
    }
}
