package com.airtribe.ridewise.utils;

import java.util.concurrent.atomic.AtomicInteger;

public class DriverIdGenerator {

    private static final AtomicInteger nextDriverId = new AtomicInteger(1000);

    public static int generateDriverId() {
        return nextDriverId.getAndIncrement();
    }
}
