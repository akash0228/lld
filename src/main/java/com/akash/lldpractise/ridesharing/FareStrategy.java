package com.akash.lldpractise.ridesharing;

public abstract class FareStrategy {

    final double perKmCharge;
    final double baseFare;
    final double perMinCharge;

    protected FareStrategy(double perKmCharge, double baseFare, double perMinCharge) {
        this.perKmCharge = perKmCharge;
        this.baseFare = baseFare;
        this.perMinCharge = perMinCharge;
    }

    abstract double calculateFare(double distance, int time);
}
