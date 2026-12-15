package com.exemple.companie.web.dto;

import com.exemple.companie.domain.car.Car;
import com.exemple.companie.domain.car.CarType;

public record CarResponse(Long id, String licensePlate, String brand, String model, String color,
                          int manufactureYear, String fuelType, int horsepower,
                          double dailyPrice, CarType carType, boolean rented) {

    public static CarResponse from(Car car) {
        return new CarResponse(car.getId(), car.getLicensePlate(), car.getBrand(), car.getModel(),
                car.getColor(), car.getManufactureYear(), car.getFuelType(), car.getHorsepower(),
                car.getDailyPrice(), car.getCarType(), car.isRented());
    }
}
