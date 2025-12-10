package com.akash.lld.couponsystem;

public class PercentageDiscountStrategy implements DiscountStrategy {

    private final double percentage;

    public PercentageDiscountStrategy(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double orderAmount) {
        return Math.max(0, orderAmount-(orderAmount*percentage)/100);
    }
}
