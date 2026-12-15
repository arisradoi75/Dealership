package com.exemple.companie.event;

public record BookingReturnedEvent(Long bookingId, Integer renterId, Long carId) implements DomainEvent {

    @Override
    public String topic() {
        return "booking.returned";
    }
}
