package com.akash.lld.parkinglot.managers;

import com.akash.lld.parkinglot.models.ParkingFloor;
import com.akash.lld.parkinglot.models.ParkingResult;
import com.akash.lld.parkinglot.models.ParkingSpot;
import com.akash.lld.parkinglot.strategies.ParkingStrategy;

public class ParkingManager {
    ParkingStrategy[] strategies;
    ParkingFloor[] floors;

    public ParkingManager(ParkingStrategy[] strategies, ParkingFloor[] floors){
        this.strategies = strategies;
        this.floors = floors;
    }

    public ParkingResult park(int strategy, int vehicleType, String vehicleNumber){
        return strategies[strategy].park(vehicleType, floors, vehicleNumber);
    }

    public int getFreeSpotCount(int vehicleType){
        int count = 0;
        for(ParkingFloor floor : floors){
            for(ParkingSpot[] parkingRow : floor.getParkingSpots()){
                for(ParkingSpot parkingSpot : parkingRow){
                    if(parkingSpot.getVehicleType() == vehicleType){
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public void removeVehicle(String spotId){
        String[] info = spotId.split("-");
        int floor = Integer.parseInt(info[0]);
        int floorRow = Integer.parseInt(info[1]);
        int floorColumn = Integer.parseInt(info[2]);
        floors[floor].getParkingSpots()[floorRow][floorColumn].removeVehicle();
    }
}
