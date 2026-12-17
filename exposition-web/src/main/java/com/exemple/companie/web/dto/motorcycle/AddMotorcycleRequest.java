package com.exemple.companie.web.dto.motorcycle;

import com.exemple.companie.domain.motorcycle.MotorcycleType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AddMotorcycleRequest(
        @NotBlank String licensePlate,
        @NotBlank String brand,
        @NotBlank String model,
        String color,
        @Min(1886) int manufactureYear,
        String fuelType,
        @Positive int horsepower,
        @Positive double dailyPrice,
        @NotNull MotorcycleType motorcycleType) {
}
