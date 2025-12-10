package com.akash.lldpractise.ridesharing;

public class Passenger implements NotificationObserver {
    private final String id;
    private final String name;
    private final String mobileNumber;
    private Location location;

    public Passenger(String id, String name, String mobileNumber, Location location) {
        this.id = id;
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.location = location;
    }

    public void changeLocation(Location newLocation) {
        location = newLocation;
    }

    public Location getLocation() {
        return location;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    @Override
    public void update(Notification notification) {
        System.out.println("Recived Notification: "+notification+" Passenger Name: "+name);
    }
}
