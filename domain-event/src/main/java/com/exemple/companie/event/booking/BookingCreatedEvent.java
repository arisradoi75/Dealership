package com.exemple.companie.event.booking;

import com.exemple.companie.event.DomainEvent;
public record BookingCreatedEvent(Long bookingId, Integer renterId, Long carId, Long motorcycleId,
                                  double totalPrice)
        implements DomainEvent {

    @Override
    public String topic() {
        return "booking.created";
    }
}
