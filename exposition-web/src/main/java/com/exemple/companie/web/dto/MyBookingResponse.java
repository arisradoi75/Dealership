package com.exemple.companie.web.dto;

import com.exemple.companie.domain.booking.Booking;
import com.exemple.companie.domain.booking.BookingStatus;
import com.exemple.companie.domain.car.Car;
import com.exemple.companie.service.BookingWithCar;

import java.time.LocalDate;

public record MyBookingResponse(Long bookingId, Long carId, String licensePlate, String brand, String model,
                                LocalDate startDate, LocalDate endDate, double totalPrice,
                                BookingStatus status) {

    public static MyBookingResponse from(BookingWithCar bookingWithCar) {
        Booking booking = bookingWithCar.booking();
        Car car = bookingWithCar.car();
        return new MyBookingResponse(
                booking.getId(),
                car.getId(),
                car.getLicensePlate(),
                car.getBrand(),
                car.getModel(),
                booking.getStartDate(),
                booking.getEndDate(),
                booking.getTotalPrice(),
                booking.getStatus());
    }
}
