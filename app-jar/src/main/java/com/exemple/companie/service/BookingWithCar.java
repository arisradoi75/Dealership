package com.exemple.companie.service;

import com.exemple.companie.domain.booking.Booking;
import com.exemple.companie.domain.car.Car;

// Rezervarea nu ține mașina în ea (doar id-ul), așa că pentru ecranul "rezervările mele"
// serviciul le aduce împreună.
public record BookingWithCar(Booking booking, Car car) {
}
