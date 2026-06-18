package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exceptions.DriverNotFoundException;
import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.repository.RideRepository;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RideService {
    private final RideRepository rideRepository; // Inject here
    private final DriverService driverService;

    public void setMatchingStrategy(RideMatchingStrategy matchingStrategy) {
        this.matchingStrategy = matchingStrategy;
    }

    public void setFareStrategy(FareStrategy fareStrategy) {
        this.fareStrategy = fareStrategy;
    }

    private  RideMatchingStrategy matchingStrategy;
    private  FareStrategy fareStrategy;

    public RideService(DriverService driverService, RideMatchingStrategy matchingStrategy, FareStrategy fareStrategy,RideRepository rideRepository) {
        this.driverService = driverService;
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
        this.rideRepository=rideRepository;
    }

    public Ride requestRide(Rider rider, double distance, VehicleType vehicleType) throws DriverNotFoundException {
        if (rider == null) {
            throw new IllegalArgumentException("Ride assignment rejected: Rider cannot be null.");
        }
        if (distance <= 0) {
            throw new IllegalArgumentException("Ride assignment rejected: Distance must be greater than 0 km.");
        }

        Ride ride = new Ride(rider,distance,vehicleType);
        List<Driver> availableDrivers = driverService.getAvailableDrivers();
        Driver matchedDriver = matchingStrategy.findDriver(rider, availableDrivers,vehicleType);

        if (matchedDriver == null) {
            ride.setStatus(RideStatus.CANCELLED);
            rideRepository.save(ride);
            System.out.println("Ride Booking Failed: No available drivers nearby.");
            return ride;
        }

        ride.setDriver(matchedDriver);
        ride.setStatus(RideStatus.ASSIGNED);
        driverService.updateDriverAvailability(matchedDriver.getId(), false);
        rideRepository.save(ride);
        System.out.println("Booking Confirmed! Ride ID: " + ride.getId() + " -> Driver "
                + matchedDriver.getName() + " is en route in a " + vehicleType);
        return ride;
    }
    public FareReceipt completeRide(int rideId) throws DriverNotFoundException {
        Ride ride = rideRepository.findById(rideId);
        if (ride == null) {
            throw new IllegalArgumentException("Completion operation failed: Ride ID " + rideId + " does not exist.");
        }
        if (ride.getRideStatus() != RideStatus.ASSIGNED) {
            throw new IllegalStateException("Completion operation failed: Cannot complete a ride that is " + ride.getRideStatus());
        }
        ride.setStatus(RideStatus.COMPLETED);
        Driver driver = ride.getDriver();
        driverService.updateDriverAvailability(driver.getId(), true);
        double newX = ride.getRider().getLocationX() + ride.getDistance();
        double newY = ride.getRider().getLocationY();
        driver.updateLocation(newX, newY);
        double totalAmount = fareStrategy.calculateFare(ride);
        rideRepository.save(ride);
        return new FareReceipt(rideId, totalAmount);
    }
    public Collection<Ride> getAllRides() {
        return rideRepository.findAll();
    }
}
