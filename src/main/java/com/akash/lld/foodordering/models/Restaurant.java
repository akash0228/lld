package com.akash.lld.foodordering.models;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Restaurant {
    String restaurantId;
    HashSet<String> foodItems;

    public Restaurant(String restaurantId){
        this.restaurantId = restaurantId;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public ArrayList<String> getFoodItems() {
        return new ArrayList<>(foodItems);
    }

    public void addFoodItems(ArrayList<String> foodItems) {
        this.foodItems.addAll(foodItems);
    }

    public void addFoodItem(String foodItem){
        foodItems.add(foodItem);
    }
}
