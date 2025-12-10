package com.akash.lldpractise.pizzaorder;

public class PizzaOrder {
    public static void main(String[] args) {
        Pizza myPizza = new MargheritaPizza();                           // Base
        myPizza = new SizeDecorator(myPizza, "Large");                   // Size
        myPizza = new ToppingDecorator(myPizza, "Jalapenos");              // Topping 1
        myPizza = new ToppingDecorator(myPizza, "Extra Cheese");        // Topping 2
        myPizza = new ToppingDecorator(myPizza, "Panner");        // Topping 3

        System.out.println("Pizza: " + myPizza.getDescription());
        System.out.println("Total Cost: ₹" + myPizza.getCost());
    }
}
