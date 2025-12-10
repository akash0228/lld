package com.akash.lldpractise.ridesharing;

public class Trip {
    private final String id;
    private final RideType rideType;
    private final String driverId;
    private final String passengerId;
    private final double fare;
    private final Location pickupLocation;
    private final Location dropLocation;
    private TripStatus tripStatus;

    public Trip(String id, RideType rideType, String driverId, String passengerId, double fare, Location pickupLocation, Location dropLocation) {
        this.id = id;
        this.rideType = rideType;
        this.driverId = driverId;
        this.passengerId = passengerId;
        this.fare = fare;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.tripStatus = TripStatus.SCHEDULED;
    }

    public String getId() {
        return id;
    }

    public double getFare() {
        return fare;
    }

    public Location getPickupLocation() {
        return pickupLocation;
    }

    public Location getDropLocation() {
        return dropLocation;
    }

    public RideType getRideType() {
        return rideType;
    }

    public String getDriverId() {
        return driverId;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public TripStatus getTripStatus() {
        return tripStatus;
    }

    public void setTripStatus(TripStatus tripStatus) {
        this.tripStatus = tripStatus;
    }
}
