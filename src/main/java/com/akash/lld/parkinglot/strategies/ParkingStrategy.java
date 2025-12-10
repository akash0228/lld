package com.akash.lld.parkinglot.strategies;

import com.akash.lld.parkinglot.models.ParkingFloor;
import com.akash.lld.parkinglot.models.ParkingResult;

public interface ParkingStrategy {
    ParkingResult park(int vehicleType, ParkingFloor[] floors, String vehicleNumber);
}
