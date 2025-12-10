package com.akash.lldpractise.ridesharing;

public class RideRequest {

    private final String id;
    private final String passengerId;
    private final Location pickupLocation;
    private final Location dropLocation;
    private final Double fare;

    public RideRequest(String id, String passengerId, Location pickupLocation, Location dropLocation, Double fare) {
        this.id = id;
        this.passengerId = passengerId;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.fare = fare;
    }

    public String getId() {
        return id;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public Location getPickupLocation() {
        return pickupLocation;
    }

    public Location getDropLocation() {
        return dropLocation;
    }

    public Double getFare() {
        return fare;
    }
}
