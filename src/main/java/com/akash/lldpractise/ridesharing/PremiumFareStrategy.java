package com.akash.lldpractise.ridesharing;

public class PremiumFareStrategy extends FareStrategy {

    protected PremiumFareStrategy(double perKmCharge, double baseFare, double perMinCharge) {
        super(perKmCharge, baseFare, perMinCharge);
    }

    @Override
    public double calculateFare(double distance, int time) {
        return baseFare+(perKmCharge*distance)+(perMinCharge*time);
    }
}
