package com.akash.lldpractise.ridesharing;

import java.util.*;

public class RideSharingService implements RideRequestSubject, NotificationSubject{
    private static RideSharingService instance;
    private final List<FareStrategy> fareStrategies;
    private final List<Trip> trips;
    private final Map<String, Driver> driverMap;
    private final Map<String, Passenger> passengerMap;
    private final Set<NotificationObserver> notificationObservers;
    private final Set<RideRequestObserver> rideRequestObservers;

    public RideSharingService() {
        this.notificationObservers = new HashSet<>();
        this.rideRequestObservers = new HashSet<>();
        this.fareStrategies = new ArrayList<>();
        this.trips = new ArrayList<>();
        this.driverMap = new HashMap<>();
        this.passengerMap = new HashMap<>();
    }

    public static synchronized RideSharingService getInstance() {
        if (instance == null) {
            instance = new RideSharingService();
        }
        return instance;
    }

    @Override
    public void addNotificationObserver(NotificationObserver observer) {
        notificationObservers.add(observer);
    }

    @Override
    public void removeNotificationObserver(NotificationObserver observer) {
        notificationObservers.remove(observer);
    }

    @Override
    public void notifyAll(Notification notification) {
        for (NotificationObserver notificationObserver : notificationObservers) {
            notificationObserver.update(notification);
        }
    }

    @Override
    public void addRideRequestObserver(RideRequestObserver observer) {
        rideRequestObservers.add(observer);
    }

    @Override
    public void removeRideRequestObserver(RideRequestObserver observer) {
        rideRequestObservers.remove(observer);
    }

    @Override
    public void notifyAll(RideRequest rideRequest) {
        for(RideRequestObserver rideRequestObserver : rideRequestObservers) {
            if ( rideRequestObserver instanceof Driver && ((Driver) rideRequestObserver).getStatus() == DriverStatus.AVAILABLE) {
                rideRequestObserver.update(rideRequest);
            }
        }
    }

    public void registerDriver() {

    }
}
