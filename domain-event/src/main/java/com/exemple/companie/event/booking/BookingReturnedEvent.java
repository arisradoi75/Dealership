package com.exemple.companie.event.booking;

import com.exemple.companie.event.DomainEvent;
public record BookingReturnedEvent(Long bookingId, Integer renterId, Long carId, Long motorcycleId)
        implements DomainEvent {

    @Override
    public String topic() {
        return "booking.returned";
    }
}
