package com.airtribe.ridewise.model;

import com.airtribe.ridewise.utils.RideIdGenerator;

public class Ride {

    private final int id;
    private final Rider rider;
    private Driver driver;
    private final double distance;
    private RideStatus rideStatus;

    public VehicleType getRequestedVehicleType() {
        return requestedVehicleType;
    }

    private final VehicleType requestedVehicleType;

    public Ride(Rider rider, double distance,VehicleType requestedVehicleType) {
        this.id = RideIdGenerator.generateRideId();
        this.rider = rider;
        this.distance = distance;
        this.rideStatus = RideStatus.REQUESTED;
        this.requestedVehicleType=requestedVehicleType;
    }

    public int getId() {
        return id;
    }

    public Rider getRider() {
        return rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public double getDistance() {
        return distance;
    }

    public RideStatus getRideStatus() {
        return rideStatus;
    }

    public void setStatus(RideStatus status) {
        this.rideStatus = status;
    }

}
