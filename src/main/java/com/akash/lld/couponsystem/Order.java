package com.akash.lld.couponsystem;

public class Order {
    private String id;
    private double amount;
    private double finalAmount;

    public Order(String id, double amount) {
        this.id = id;
        this.amount = amount;
        this.finalAmount = amount;
    }

    public String getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }
}
