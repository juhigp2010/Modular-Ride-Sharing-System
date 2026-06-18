package com.airtribe.ridewise.model;

import com.airtribe.ridewise.utils.DriverIdGenerator;

public class Driver {
    private final int id;
    private final String name;
    private double currentLocationX;
    private double currentLocationY;
    private boolean isAvailable ;
    private final VehicleType vehicleType;
    private int tripCount;

    public Driver( String name, double currentLocationX, double currentLocationY, VehicleType vehicleType) {
        this.id = DriverIdGenerator.generateDriverId();
        this.name = name;
        this.currentLocationX = currentLocationX;
        this.currentLocationY = currentLocationY;
        this.isAvailable = true;
        this.vehicleType = vehicleType;
        this.tripCount=0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCurrentLocationX() {
        return currentLocationX;
    }

    public double getCurrentLocationY() {
        return currentLocationY;
    }
    public void setAvailable(boolean available)
    { this.isAvailable = available; }

    public boolean isAvailable() {
        return isAvailable;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
    public void updateLocation(double x, double y)
    { this.currentLocationX = x; this.currentLocationY = y; }
    public int getTripCount()
    { return tripCount; }
    public void incrementTripCount()
    { this.tripCount++; }
}
