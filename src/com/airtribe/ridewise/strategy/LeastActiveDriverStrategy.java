package com.airtribe.ridewise.strategy;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.VehicleType;

import java.util.Comparator;
import java.util.List;

public class LeastActiveDriverStrategy implements RideMatchingStrategy{
    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers, VehicleType vehicleType) {
        return drivers.stream()
                .filter(driver -> driver.isAvailable() && driver.getVehicleType().equals(vehicleType))
                .min(Comparator.comparingInt(Driver::getTripCount))
                .orElse(null);
    }
}
