package com.airtribe.ridewise.main;

import com.airtribe.ridewise.config.AppConfig;
import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.service.RiderService;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.PeakHoursStrategy;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AppConfig container = new AppConfig();
        RiderService riderService = container.getRiderService();
        DriverService driverService = container.getDriverService();
        RideService rideService = container.getRideService();

        Scanner scanner = new Scanner(System.in);
        System.out.println("==========================================");
        System.out.println("       WELCOME TO RIDEWISE CLI SYSTEM     ");
        System.out.println("==========================================");

        while (true) {
            try {
                System.out.println("\n--- MAIN MENU ---");
                System.out.println("1. Register Rider | 2. Register Driver | 3. Show Available Drivers | 4. Book a Ride | 5. Complete Ride | 6. Audit History | 7. Exit");
                System.out.print("Select operational command (1-7): ");

                int option = Integer.parseInt(scanner.nextLine().trim());

                switch (option) {
                    case 1 -> {
                        System.out.print("Enter Rider Full Name: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Enter Starting X & Y (spaces): ");
                        double x = scanner.nextDouble();
                        double y = scanner.nextDouble();
                        scanner.nextLine(); // Clear buffer

                        int riderId = riderService.registerRider(name, x, y);
                        System.out.println("✔ Saved under Profile ID: " + riderId);
                    }
                    case 2 -> {
                        System.out.print("Enter Driver Full Name: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Enter Spatial X & Y (spaces): ");
                        double x = scanner.nextDouble();
                        double y = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Enter Operating Tier (BIKE, AUTO, CAR): ");
                        VehicleType type = VehicleType.valueOf(scanner.nextLine().trim().toUpperCase());

                        Driver driver = driverService.registerDriver(name, x, y, type);

                        System.out.println("✔ Saved under Fleet ID: " + driver.getId());
                    }
                    case 3 -> {
                        System.out.println("\n--- LIVE AVAILABLE FLEET LOGS ---");
                        driverService.getAvailableDrivers().forEach(d ->
                                System.out.println(" • ID: " + d.getId() + " | Name: " + d.getName() + " | Class: " + d.getVehicleType()));
                    }
                    case 4 -> {
                        System.out.print("Enter Rider ID: ");
                        int riderId = Integer.parseInt(scanner.nextLine().trim());
                        Rider rider = riderService.getRiderById(riderId);

                        if (rider == null) {
                            System.out.println("❌ Operational Error: Rider profile matching sequence not found.");
                            break;
                        }

                        System.out.print("Enter Destination Distance (km): ");
                        double dist = Double.parseDouble(scanner.nextLine().trim());
                        System.out.print("Select Requested Tier Class (BIKE, AUTO, CAR): ");
                        VehicleType preference = VehicleType.valueOf(scanner.nextLine().trim().toUpperCase());
                        if (dist > 15.0) {
                            System.out.println("[i] Long-distance trip. Switching to PeakHourFareStrategy.");
                            rideService.setFareStrategy(new PeakHoursStrategy());
                        } else {
                            rideService.setFareStrategy(new DefaultFareStrategy());
                        }

                        Ride ride = rideService.requestRide(rider,dist,preference);
                        System.out.println("Transaction ID: " + ride.getId() + " | Booking Status: " + ride.getRideStatus());
                    }
                    case 5 -> {
                        System.out.print("Enter Transaction ID (Integer): ");
                        int rideId = Integer.parseInt(scanner.nextLine().trim());

                        FareReceipt receipt = rideService.completeRide(rideId);
                        System.out.println("\n" + receipt);
                    }
                    case 6 -> {
                        System.out.println("\n--- SYSTEM-WIDE AUDIT HISTORIES ---");
                        rideService.getAllRides().forEach(r -> System.out.println(" • Trip Ref: " + r.getId() + " | Client: " + r.getRider().getName() + " | State: " + r.getRideStatus()));
                    }
                    case 7 -> {
                        System.out.println("Terminating core components safely... Goodbye!");
                        scanner.close();
                        return;
                    }
                    default -> System.out.println("❌ Processing failure: Choose values 1 through 7 only.");
                }
            } catch (Exception e) {
                System.out.println("❌ Execution Exception Boundary Trap: " + e.getMessage());
            }
        }
    }
}
