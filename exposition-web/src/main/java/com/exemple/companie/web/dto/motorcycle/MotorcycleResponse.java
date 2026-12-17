package com.exemple.companie.web.dto.motorcycle;

import com.exemple.companie.domain.motorcycle.MotorcycleType;

public record MotorcycleResponse(Long id, String licensePlate, String brand, String model, String color,
                                 int manufactureYear, String fuelType, int horsepower,
                                 double dailyPrice, MotorcycleType motorcycleType, boolean rented) {
}
