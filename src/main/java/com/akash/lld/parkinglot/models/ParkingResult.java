package com.akash.lld.parkinglot.models;

public class ParkingResult {
    int status;
    String spotId;
    String vehicleNumber;
    String ticketId;

    public ParkingResult(int status, String spotId, String vehicleNumber, String ticketId){
        this.status = status;
        this.spotId = spotId;
        this.vehicleNumber = vehicleNumber;
        this.ticketId = ticketId;
    }

    public int getStatus() {
        return status;
    }

    public String getSpotId() {
        return spotId;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    @Override
    public String toString() {
        return "ParkingResult{" +
                "status=" + status +
                ", spotId='" + spotId + '\'' +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", ticketId='" + ticketId + '\'' +
                '}';
    }
}
