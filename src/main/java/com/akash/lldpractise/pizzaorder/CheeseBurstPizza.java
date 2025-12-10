package com.akash.lldpractise.pizzaorder;

public class CheeseBurstPizza implements Pizza {
    @Override
    public String getDescription() {
        return "Cheese Burst Pizza";
    }

    @Override
    public double getCost() {
        return 150.0;
    }
}
