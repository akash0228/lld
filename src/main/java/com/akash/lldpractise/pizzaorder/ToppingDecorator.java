package com.akash.lldpractise.pizzaorder;

public class ToppingDecorator extends PizzaDecorator {

    private String topping;
    private double toppingCost;

    public ToppingDecorator(Pizza pizza, String topping) {
        super(pizza);
        this.topping = topping;

        switch (topping) {
            case "Olives": toppingCost = 20; break;
            case "Jalapenos": toppingCost = 25; break;
            case "Extra Cheese": toppingCost = 30; break;
            case "Mushrooms": toppingCost = 15; break;
            case "Panner": toppingCost = 25; break;
            default: toppingCost = 0;
        }
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + "," + topping;
    }

    @Override
    public double getCost() {
        return pizza.getCost() + toppingCost;
    }

}
