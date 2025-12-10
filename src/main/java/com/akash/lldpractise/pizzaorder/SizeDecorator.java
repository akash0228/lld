package com.akash.lldpractise.pizzaorder;

public class SizeDecorator extends PizzaDecorator {

    private String size;
    private double multiplier;

    public SizeDecorator(Pizza pizza, String size) {
        super(pizza);
        this.size = size;

        switch (size){
            case "Small" : multiplier = 1.0; break;
            case "Medium" : multiplier = 1.2; break;
            case "Large" : multiplier = 1.5; break;
            default: throw new IllegalArgumentException("Invalid size");
        }
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() +" [" + size+ "]";
    }

    @Override
    public double getCost() {
        return pizza.getCost() * multiplier;
    }
}
