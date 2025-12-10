package com.akash.lld.parkinglot.managers;

import com.akash.lld.logger.Logger;
import com.akash.lld.parkinglot.models.ParkingResult;

import java.util.HashMap;

public class SearchManager {
    HashMap<String, ParkingResult> cache;

    public SearchManager(){
        cache = new HashMap<>();
    }

    public void index(ParkingResult result){
        cache.put(result.getSpotId(), result);
        cache.put(result.getTicketId(), result);
        cache.put(result.getVehicleNumber(), result);
    }

    public ParkingResult searchVehicle(String query){
        if(cache.containsKey(query)){
            return cache.get(query);
        }
        Logger.getInstance().log(query);
        throw new RuntimeException("Data Found!");
    }
}
