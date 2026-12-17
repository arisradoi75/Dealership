package com.exemple.companie.web.dto.booking;

import com.exemple.companie.domain.booking.Booking;
import com.exemple.companie.domain.booking.BookingStatus;

import java.time.LocalDate;


public record BookingResponse(Long id, Integer renterId, Long carId, Long motorcycleId, LocalDate startDate,
                              LocalDate endDate, double totalPrice, BookingStatus status) {

    public static BookingResponse from(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getRenterId(),
                booking.getCarId(),
                booking.getMotorcycleId(),
                booking.getStartDate(),
                booking.getEndDate(),
                booking.getTotalPrice(),
                booking.getStatus());
    }
}
