package com.akash.lldpractise.ridesharing;

import java.util.ArrayList;
import java.util.List;

public class Driver implements RideRequestObserver,NotificationObserver {
    private final String id;
    private final String name;
    private final String mobileNumber;
    private final String vehicleNumber;
    private final DriverStatus status;
    private Location location;
    private final List<RideRequest> rideRequests;

    public Driver(String id, String name, String mobileNumber, String vehicleNumber, Location location) {
        this.id = id;
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.vehicleNumber = vehicleNumber;
        this.status = DriverStatus.AVAILABLE;
        this.location = location;
        this.rideRequests = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public DriverStatus getStatus() {
        return status;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public Location getLocation() {
        return location;
    }

    public void changeLocation(Location location) {
        this.location = location;
    }

    @Override
    public void update(RideRequest rideRequest) {
        rideRequests.add(rideRequest);
    }

    public List<RideRequest> getRideRequests() {
        return rideRequests;
    }

    @Override
    public void update(Notification notification) {
        System.out.println("Recived Notification: "+notification+" Driver Name: "+name);
    }
}
