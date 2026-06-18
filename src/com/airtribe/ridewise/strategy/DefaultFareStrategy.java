package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

public class DefaultFareStrategy implements FareStrategy{
    @Override

    public double calculateFare(Ride ride) {
        double baseRate = ride.getRequestedVehicleType().getBaseRate();
        double baseFare = 40;
        return baseFare + (ride.getDistance() * baseRate);
    }
}
