package com.exemple.companie.web.dto;

import com.exemple.companie.domain.car.Car;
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

    // O mașină nouă se creează doar prin Car.register: id-ul rămâne null și mașina începe liberă.
    public Car toCar() {
        return Car.register(licensePlate, brand, model, color, manufactureYear,
                fuelType, horsepower, dailyPrice, carType);
    }
}
