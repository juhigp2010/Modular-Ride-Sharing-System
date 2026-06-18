package com.airtribe.ridewise.model;

import com.airtribe.ridewise.utils.RiderIdGenerator;

public class Rider {

    private final int id;
    private final String name;
    private double locationX;
    private double locationY;

    public Rider(String name, double locationX, double locationY) {
        this.id = RiderIdGenerator.generateRiderId();
        this.name = name;
        this.locationX = locationX;
        this.locationY = locationY;
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getLocationX() {
        return locationX;
    }

    public double getLocationY() {
        return locationY;
    }
    public void setLocation(double x, double y) { this.locationX = x; this.locationY = y; }

}
