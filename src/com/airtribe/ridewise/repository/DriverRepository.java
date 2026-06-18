package com.airtribe.ridewise.repository;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DriverRepository {
    private final Map<Integer, Driver> drivers = new HashMap<>();

    public void saveDriver(Driver driver)
    {
        drivers.put(driver.getId(),driver);
    }
    public List<Driver> findAllAvailableDriver()
    {   return drivers.values().stream()
            .filter(Driver::isAvailable)
            .collect(Collectors.toList());
    }

    public Driver findById(int driverId) {
        return drivers.get(driverId);
    }
}
