package com.akash.lld.parkinglot.strategies;

import com.akash.lld.parkinglot.models.ParkingFloor;
import com.akash.lld.parkinglot.models.ParkingResult;
import com.akash.lld.parkinglot.models.ParkingSpot;

public class NearestParkingStrategy implements ParkingStrategy {

    @Override
    public ParkingResult park(int vehicleType, ParkingFloor[] floors, String vehicleNumber) {
        for(ParkingFloor floor : floors){
            if(floor.getFreeSpotCount(vehicleType) > 0){
                ParkingSpot[][] parkingSpots = floor.getParkingSpots();
                for(ParkingSpot[] parkingRow : parkingSpots){
                    for(ParkingSpot parkingSpot : parkingRow){
                        if(parkingSpot.getVehicleType() == vehicleType && !parkingSpot.isParked()){
                            parkingSpot.parkVehicle();
                            return new ParkingResult(200, parkingSpot.getSpotId(), vehicleNumber, "200"+parkingSpot.getSpotId()+vehicleNumber);
                        }
                    }
                }
            }
        }
        return new ParkingResult(404,"-1", vehicleNumber, "-1"+vehicleNumber);
    }
}
