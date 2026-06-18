package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exceptions.DriverNotFoundException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.repository.DriverRepository;

import java.util.List;

public class DriverService {
    private final DriverRepository driverRepository;
    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }
    public void updateDriverAvailability(int driverId, boolean isAvailable) throws DriverNotFoundException {
        Driver driver = driverRepository.findById(driverId);

        if (driver == null) {
            throw new DriverNotFoundException("driver is not present with given" +driverId);
        }
        driver.setAvailable(isAvailable);
        driverRepository.saveDriver(driver);
    }

    public List<Driver> getAvailableDrivers()
    {
        return driverRepository.findAllAvailableDriver();
    }

    public Driver registerDriver(String name, double x, double y, VehicleType type) {
        Driver driver = new Driver(name,x,y,type);
        driverRepository.saveDriver(driver);
        return driverRepository.findById(driver.getId());
    }
}
