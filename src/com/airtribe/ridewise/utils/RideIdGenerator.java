package com.airtribe.ridewise.utils;

import java.util.concurrent.atomic.AtomicInteger;

public class RideIdGenerator {
    private static final AtomicInteger nextRideId = new AtomicInteger(2000);
    public static int generateRideId() {
        return nextRideId.getAndIncrement();
    }
}
