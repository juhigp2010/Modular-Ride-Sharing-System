package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.VehicleType;

import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy{
    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers, VehicleType vehicleType) {
        Driver nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver : drivers) {
            if (driver.isAvailable() && driver.getVehicleType().equals(vehicleType)) {
                double dist = Math.sqrt(Math.pow(driver.getCurrentLocationX() - rider.getLocationX(), 2) +
                        Math.pow(driver.getCurrentLocationY() - rider.getLocationY(), 2));
                if (dist < minDistance) {
                    minDistance = dist;
                    nearest = driver;
                }
            }
        }
        return nearest;
    }

}
