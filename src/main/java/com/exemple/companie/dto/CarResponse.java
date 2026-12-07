package com.exemple.companie.dto;

import com.exemple.companie.model.Car;
import com.exemple.companie.model.CarType;

public record CarResponse(Long id, String licensePlate, String brand, String model, String color,
                          int manufactureYear, String fuelType, int horsepower,
                          double dailyPrice, CarType carType, boolean rented) {

    public static CarResponse from(Car car) {
        return new CarResponse(car.getId(), car.getNrInmatriculare(), car.getMarca(), car.getModel(),
                car.getCuloare(), car.getAnFabricatie(), car.getTipCombustibil(), car.getPutere(),
                car.getPret(), car.getCarType(), car.isRented());
    }
}
