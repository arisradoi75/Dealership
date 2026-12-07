package com.exemple.companie.dto;

import com.exemple.companie.model.Booking;
import com.exemple.companie.model.BookingStatus;
import com.exemple.companie.model.Car;

import java.time.LocalDate;

public record MyBookingResponse(Long bookingId, Long carId, String licensePlate, String brand, String model,
                                LocalDate startDate, LocalDate endDate, double totalPrice,
                                BookingStatus status) {

    public static MyBookingResponse from(Booking booking) {
        Car car = booking.getCar();
        return new MyBookingResponse(
                booking.getId(),
                car.getId(),
                car.getNrInmatriculare(),
                car.getMarca(),
                car.getModel(),
                booking.getStartDate(),
                booking.getEndDate(),
                booking.getTotalPrice(),
                booking.getStatus());
    }
}
