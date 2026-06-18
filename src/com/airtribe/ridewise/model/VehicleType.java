package com.airtribe.ridewise.model;

public enum VehicleType {
    BIKE(5.0), AUTO(8.0), CAR(12.0);

    private final double baseRate;

    VehicleType(double baseRate) {
        this.baseRate = baseRate;
    }

    public double getBaseRate() {
        return baseRate;
    }
}
