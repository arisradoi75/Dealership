package com.exemple.companie.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingDTO {
    private Long carId;
    private LocalDate startDate;
    private LocalDate endDate;
}
