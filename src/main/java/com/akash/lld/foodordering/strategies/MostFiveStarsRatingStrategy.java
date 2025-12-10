package com.akash.lld.foodordering.strategies;

import com.akash.lld.foodordering.models.Order;
import com.akash.lld.foodordering.models.Rating;
import com.akash.lld.foodordering.models.Restaurant;
import com.akash.lld.foodordering.observers.OrderObserver;

import java.util.HashMap;
import java.util.List;

public class MostFiveStarsRatingStrategy implements RatingStrategy, OrderObserver {

    HashMap<String, HashMap<String, Integer>>  foodItemRestaurantMap;

    @Override
    public void update(Order order) {
        if(order.getRating() == 5){
            if(!foodItemRestaurantMap.containsKey(order.getFoodItemId())){
                foodItemRestaurantMap.put(order.getFoodItemId(), new HashMap<>());
            }
            HashMap<String, Integer> restaurantRatingMap = foodItemRestaurantMap.get(order.getFoodItemId());
            restaurantRatingMap.put(order.getRestaurantId(), restaurantRatingMap.getOrDefault(order.getRestaurantId(), 0)+1);
        }
    }

    @Override
    public List<String> getRestaurants(String foodItemId) {
        return foodItemRestaurantMap.get(foodItemId).keySet().stream().toList();
    }
}
