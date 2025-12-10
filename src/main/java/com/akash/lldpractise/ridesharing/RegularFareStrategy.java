package com.akash.lldpractise.ridesharing;

public class RegularFareStrategy extends FareStrategy {

    protected RegularFareStrategy(double perKmCharge, double baseFare, double perMinCharge) {
        super(perKmCharge, baseFare, perMinCharge);
    }

    @Override
    public double calculateFare(double distance, int time) {
        return baseFare+(perKmCharge*distance)+(perMinCharge*time);
    }
}
