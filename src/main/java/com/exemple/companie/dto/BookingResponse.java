package com.exemple.companie.dto;

import com.exemple.companie.model.Booking;
import com.exemple.companie.model.BookingStatus;

import java.time.LocalDate;

// Ce trimitem clientului: doar id-uri, fără entitățile User/Car (deci fără parolă sau token).
public record BookingResponse(Long id, Integer renterId, Long carId, LocalDate startDate,
                              LocalDate endDate, double totalPrice, BookingStatus status) {

    public static BookingResponse from(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getUser().getUserId(),
                booking.getCar().getId(),
                booking.getStartDate(),
                booking.getEndDate(),
                booking.getTotalPrice(),
                booking.getStatus());
    }
}
