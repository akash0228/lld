package com.akash.lld.foodordering.manager;

import com.akash.lld.foodordering.models.Restaurant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RestaurantManager {
    HashMap<String, Restaurant> restaurants;
    public RestaurantManager(){
        restaurants = new HashMap<>();
    }

    public void addRestaurant(Restaurant restaurant) {
        restaurants.put(restaurant.getRestaurantId(), restaurant);
    }

    public List<Restaurant> getRestaurants(){
        return new ArrayList<>(restaurants.values());
    }

    public List<Restaurant> getRestaurantsByFoodItem(String foodItemId){
       return restaurants.values().stream().filter( it -> it.getFoodItems().contains(foodItemId)).toList();
    }

    public List<String> getFoodItems(String restaurantId){
        if(!restaurants.containsKey(restaurantId))
            return List.of();

        return restaurants.get(restaurantId).getFoodItems();
    }
}
