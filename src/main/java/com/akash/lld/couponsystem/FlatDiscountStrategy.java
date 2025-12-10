package com.akash.lld.couponsystem;

public class FlatDiscountStrategy implements DiscountStrategy {
    private final double amount;

    public FlatDiscountStrategy(double amount) {
        this.amount = amount;
    }

    @Override
    public double applyDiscount(double orderAmount) {
        return Math.max(0, orderAmount - amount);
    }
}
