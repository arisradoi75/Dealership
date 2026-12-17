package com.exemple.companie.web.dto.car;

import com.exemple.companie.domain.car.CarType;

public record CarResponse(Long id, String licensePlate, String brand, String model, String color,
                          int manufactureYear, String fuelType, int horsepower,
                          double dailyPrice, CarType carType, boolean rented) {
}
