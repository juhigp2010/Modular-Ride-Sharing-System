package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exceptions.RiderNotFoundException;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.repository.RiderRepository;

public class RiderService {
    private final RiderRepository riderRepository;
    public RiderService(RiderRepository riderRepository) {
        this.riderRepository = riderRepository;
    }
    public int registerRider(String name,double locationX,double locationY)
    {
        Rider r1=new Rider(name,locationX,locationY);
        riderRepository.saveRider(r1);
        return r1.getId();
    }
     public Rider getRiderById(int id) throws RiderNotFoundException {
        Rider rider=riderRepository.findById(id);
        if(rider==null)
            throw new RiderNotFoundException("Rider is not present with given id"+id);
        return rider;
    }

}
