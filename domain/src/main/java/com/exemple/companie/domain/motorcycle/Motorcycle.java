package com.exemple.companie.domain.motorcycle;

import com.exemple.companie.domain.DDD;
import com.exemple.companie.domain.booking.RentalPeriod;
import com.exemple.companie.domain.exception.BusinessRuleViolationException;
import com.exemple.companie.domain.exception.ConflictException;

@DDD.Aggregate
public class Motorcycle {

    private Long id;
    private String licensePlate;
    private String brand;
    private String model;
    private String color;
    private int manufactureYear;
    private String fuelType;
    private int horsepower;
    private double dailyPrice;
    private MotorcycleType motorcycleType;
    private boolean rented;


    protected Motorcycle() {
    }

    public void rent(){
        if(rented){
            throw new ConflictException("Motorcycle is already rented");
        }
        rented = true;
    }

    public static Motorcycle register(String licensePlate, String brand, String model, String color,
                                      int manufactureYear, String fuelType, int horsepower,
                                      double dailyPrice , MotorcycleType motorcycleType){
        if(dailyPrice <= 0 || motorcycleType == null){
            throw new BusinessRuleViolationException("A motorcycle needs a positive daily price");
        }
        Motorcycle motorcycle = new Motorcycle();
        motorcycle.licensePlate = licensePlate;
        motorcycle.brand = brand;
        motorcycle.model = model;
        motorcycle.color = color;
        motorcycle.manufactureYear = manufactureYear;
        motorcycle.fuelType = fuelType;
        motorcycle.horsepower = horsepower;
        motorcycle.dailyPrice = dailyPrice;
        motorcycle.motorcycleType = motorcycleType;
        motorcycle.rented = false;
        return motorcycle;
    }
    public void giveBack() {
        rented = false;
    }

    public double priceFor(RentalPeriod period){
        return Math.round(dailyPrice * period.days() * motorcycleType.priceFactor() * 100) / 100.0;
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

    public MotorcycleType getMotorcycleType() {
        return motorcycleType;
    }

    public boolean isRented() {
        return rented;
    }
}
