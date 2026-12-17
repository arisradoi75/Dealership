package com.exemple.companie.web.dto.booking;

import com.exemple.companie.domain.booking.Booking;
import com.exemple.companie.domain.booking.BookingStatus;
import com.exemple.companie.domain.car.Car;
import com.exemple.companie.domain.motorcycle.Motorcycle;

import java.time.LocalDate;

public record MyBookingResponse(Long bookingId, Long carId, Long motorcycleId, String licensePlate, String brand, String model,
                                LocalDate startDate, LocalDate endDate, double totalPrice,
                                BookingStatus status) {

    public static MyBookingResponse from(Booking booking) {
        Car car = booking.getCar();
        Motorcycle motorcycle = booking.getMotorcycle();
        boolean isCar = car != null;
        return new MyBookingResponse(
                booking.getId(),
                booking.getCarId(),
                booking.getMotorcycleId(),
                isCar ? car.getLicensePlate() : motorcycle.getLicensePlate(),
                isCar ? car.getBrand() : motorcycle.getBrand(),
                isCar ? car.getModel() : motorcycle.getModel(),
                booking.getStartDate(),
                booking.getEndDate(),
                booking.getTotalPrice(),
                booking.getStatus());
    }
}
