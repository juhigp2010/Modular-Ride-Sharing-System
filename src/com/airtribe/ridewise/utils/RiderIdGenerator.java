package com.airtribe.ridewise.utils;

import java.util.concurrent.atomic.AtomicInteger;

public class RiderIdGenerator {
    private static final AtomicInteger nextRiderId = new AtomicInteger(3000);
    public static int generateRiderId() {
        return nextRiderId.getAndIncrement();
    }
}
