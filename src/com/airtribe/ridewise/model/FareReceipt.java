package com.airtribe.ridewise.model;

import java.util.Date;

public class FareReceipt {
    private final int rideId;
    private final double amount;
    private final Date generatedAt;
    public FareReceipt(int rideId, double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Receipt generation failed: Amount cannot be negative.");
        }
        this.rideId = rideId;
        this.amount = amount;
        this.generatedAt = new Date(); // Captures the exact completion time
    }
    public int getRideId() {
        return rideId;
    }

    public double getAmount() {
        return amount;
    }

    public Date getGeneratedAt() {
        return generatedAt;
    }

    @Override
    public String toString() {
        return "====================================\n" +
                "             RIDEWISE RECEIPT       \n" +
                "====================================\n" +
                " Booking Reference ID : TRIP_" + rideId + "\n" +
                " Total Amount Billed  : $" + String.format("%.2f", amount) + "\n" +
                " Transaction Date     : " + generatedAt + "\n" +
                "====================================\n";
    }
}
