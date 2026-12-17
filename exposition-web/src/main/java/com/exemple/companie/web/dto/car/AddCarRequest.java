package com.exemple.companie.web.dto.car;

import com.exemple.companie.domain.car.CarType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AddCarRequest(
        @NotBlank String licensePlate,
        @NotBlank String brand,
        @NotBlank String model,
        String color,
        @Min(1886) int manufactureYear,
        String fuelType,
        @Positive int horsepower,
        @Positive double dailyPrice,
        @NotNull CarType carType) {
}
