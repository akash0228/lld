package com.akash.lld.parkinglot.models;

public class ParkingSpot {
    String spotId;
    int vehicleType;
    boolean isParked = false;

    public ParkingSpot(String spotId, int vehicleType){
        this.spotId = spotId;
        this.vehicleType = vehicleType;
    }

    public boolean isParked() {
        return isParked;
    }

    public int getVehicleType() {
        return vehicleType;
    }

    public String getSpotId() {
        return spotId;
    }

    public void parkVehicle(){
        isParked = true;
    }

    public void removeVehicle(){
        isParked = false;
    }
}
