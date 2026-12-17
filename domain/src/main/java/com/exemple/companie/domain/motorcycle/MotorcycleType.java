package com.exemple.companie.domain.motorcycle;

public enum MotorcycleType {
    AUTOMATIC(0.9),
    MANUAL(1.5);


    private final double priceFactor;

    MotorcycleType(double priceFactor) {
        this.priceFactor = priceFactor;
    }

    public double priceFactor(){
        return priceFactor;
    }
}



