package com.airtribe.ridewise.repository;

import com.airtribe.ridewise.model.Ride;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class RideRepository {
    private final Map<Integer, Ride> rides = new HashMap<>();
    public void save(Ride ride) {
        if (ride == null) {
            throw new IllegalArgumentException("Cannot save a null ride record.");
        }
        rides.put(ride.getId(), ride);
    }
    public Ride findById(int id) {
        return rides.get(id);
    }

    public Collection<Ride> findAll() {
        return rides.values();
    }
}
