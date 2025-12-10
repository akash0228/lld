package com.akash.lldpractise.ridesharing;

public interface RideRequestSubject {
    void addRideRequestObserver(RideRequestObserver observer);
    void removeRideRequestObserver(RideRequestObserver observer);
    void notifyAll(RideRequest rideRequest);
}
