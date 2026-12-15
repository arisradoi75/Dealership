package com.exemple.companie.web.dto;

import com.exemple.companie.domain.booking.Booking;
import com.exemple.companie.domain.booking.BookingStatus;

import java.time.LocalDate;


public record BookingResponse(Long id, Integer renterId, Long carId, LocalDate startDate,
                              LocalDate endDate, double totalPrice, BookingStatus status) {

    public static BookingResponse from(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getRenterId(),
                booking.getCarId(),
                booking.getStartDate(),
                booking.getEndDate(),
                booking.getTotalPrice(),
                booking.getStatus());
    }
}
