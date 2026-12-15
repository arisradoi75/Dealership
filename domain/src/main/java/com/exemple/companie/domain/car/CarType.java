package com.exemple.companie.domain.car;

public enum CarType {
    ELECTRIC(0.9),   // 10% reducere
    FUEL(1.5);       // 50% adaos

    private final double priceFactor;

    CarType(double priceFactor) {
        this.priceFactor = priceFactor;
    }

    public double priceFactor() {
        return priceFactor;
    }
}
