package com.airtribe.ridewise.config;

import com.airtribe.ridewise.repository.DriverRepository;
import com.airtribe.ridewise.repository.RideRepository;
import com.airtribe.ridewise.repository.RiderRepository;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.service.RiderService;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;

public class AppConfig {
    private final RiderRepository riderRepository;
    private final DriverRepository driverRepository;
    private final RideRepository rideRepository;

    // Services
    private final RiderService riderService;
    private final DriverService driverService;
    private final RideService rideService;

   public AppConfig(){

        this.riderRepository = new RiderRepository();
        this.driverRepository = new DriverRepository();
        this.rideRepository = new RideRepository();
        this.riderService = new RiderService(riderRepository);
        this.driverService = new DriverService(driverRepository);
        RideMatchingStrategy initialMatch = new NearestDriverStrategy();
        FareStrategy initialFare = new DefaultFareStrategy();

        this.rideService = new RideService(driverService,initialMatch,initialFare,rideRepository);
    }

    public RiderService getRiderService() { return riderService; }
    public DriverService getDriverService() { return driverService; }
    public RideService getRideService() { return rideService; }
}
