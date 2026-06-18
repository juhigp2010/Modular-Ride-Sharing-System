package com.airtribe.ridewise.repository;

import com.airtribe.ridewise.model.Rider;
import java.util.HashMap;
import java.util.Map;

public class RiderRepository {
    private final Map<Integer, Rider> riders = new HashMap<>();
    public void saveRider(Rider rider)
    {
        riders.put(rider.getId(),rider);
    }
    public Rider findById(int id) {
        return riders.get(id);
    }
}
