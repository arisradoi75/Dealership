package com.exemple.companie.dto;

import com.exemple.companie.model.Car;
import com.exemple.companie.model.CarType;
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

    // Id-ul rămâne null: clientul nu poate suprascrie o mașină existentă.
    public Car toCar() {
        return new Car(null, licensePlate, brand, model, color, manufactureYear,
                fuelType, horsepower, dailyPrice, carType, false);
    }
}
