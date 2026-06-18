package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

public class PeakHoursStrategy implements FareStrategy{
    @Override
    public double calculateFare(Ride ride) {
        double baseRate = ride.getRequestedVehicleType().getBaseRate();
        double baseFare = 60;
        return baseFare + (ride.getDistance() * baseRate);
    }
}
