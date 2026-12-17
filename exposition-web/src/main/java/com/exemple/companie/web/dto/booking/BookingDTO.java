package com.exemple.companie.web.dto.booking;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingDTO {
    // Se trimite ori carId (la /rent), ori motorcycleId (la /rent-motorcycle). Verifică service-ul.
    private Long carId;
    private Long motorcycleId;
    @NotNull
    @FutureOrPresent
    private LocalDate startDate;
    @NotNull
    private LocalDate endDate;
}
