package com.akash.lld.parkinglot.models;

import java.util.HashMap;

public class ParkingFloor {
    HashMap<Integer, Integer> freeSpotCount;
    ParkingSpot[][] parkingSpots;

    public ParkingFloor(ParkingSpot[][] parkingSpots){
        freeSpotCount = new HashMap<>();
        this.parkingSpots = parkingSpots;
        initialiseSpotCount();
    }

    private void initialiseSpotCount(){
        for(ParkingSpot[] parkingRow : parkingSpots){
            for(ParkingSpot parkingSpot : parkingRow){
                freeSpotCount.put(parkingSpot.vehicleType, freeSpotCount.getOrDefault(parkingSpot.vehicleType, 0)+1);
            }
        }
    }

    public int getFreeSpotCount(int vehicleType){
        return freeSpotCount.getOrDefault(vehicleType,0);
    }

    public ParkingSpot[][] getParkingSpots() {
        return parkingSpots;
    }
}
