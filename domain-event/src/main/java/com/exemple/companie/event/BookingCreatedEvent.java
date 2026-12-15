package com.exemple.companie.event;

public record BookingCreatedEvent(Long bookingId, Integer renterId, Long carId, double totalPrice)
        implements DomainEvent {

    @Override
    public String topic() {
        return "booking.created";
    }
}
