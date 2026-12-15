package com.exemple.companie.domain.car;

import com.exemple.companie.domain.DDD;
import com.exemple.companie.domain.booking.RentalPeriod;
import com.exemple.companie.domain.exception.BusinessRuleViolationException;
import com.exemple.companie.domain.exception.ConflictException;

// AGGREGATE ROOT: singura "ușă" prin care se modifică o mașină.
// Nu are adnotări JPA: legătura cu tabelul "cars" e în infrastructure (META-INF/orm/car.orm.xml).
@DDD.Aggregate
public class Car {

    private Long id;
    private String licensePlate;
    private String brand;
    private String model;
    private String color;
    private int manufactureYear;
    private String fuelType;
    private int horsepower;
    private double dailyPrice;
    private CarType carType;
    private boolean rented;

    // Cerut de Hibernate ca să poată reconstrui obiectul din baza de date. Codul nostru nu-l folosește.
    protected Car() {
    }

    // Singurul mod de a crea o mașină nouă: regulile se verifică aici, nu în controller.
    public static Car register(String licensePlate, String brand, String model, String color,
                               int manufactureYear, String fuelType, int horsepower,
                               double dailyPrice, CarType carType) {
        if (dailyPrice <= 0 || carType == null) {
            throw new BusinessRuleViolationException("A car needs a positive daily price and a type");
        }
        Car car = new Car();
        car.licensePlate = licensePlate;
        car.brand = brand;
        car.model = model;
        car.color = color;
        car.manufactureYear = manufactureYear;
        car.fuelType = fuelType;
        car.horsepower = horsepower;
        car.dailyPrice = dailyPrice;
        car.carType = carType;
        car.rented = false;
        return car;
    }

    // Mașina își apără singură regula: nu poate fi închiriată de două ori.
    public void rent() {
        if (rented) {
            throw new ConflictException("Car is already rented");
        }
        rented = true;
    }

    public void giveBack() {
        rented = false;
    }

    // Regula de preț locuiește lângă datele pe care le folosește (preț/zi și tipul mașinii).
    public double priceFor(RentalPeriod period) {
        return Math.round(dailyPrice * period.days() * carType.priceFactor() * 100) / 100.0;
    }

    public Long getId() {
        return id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public int getManufactureYear() {
        return manufactureYear;
    }

    public String getFuelType() {
        return fuelType;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public CarType getCarType() {
        return carType;
    }

    public boolean isRented() {
        return rented;
    }
}
