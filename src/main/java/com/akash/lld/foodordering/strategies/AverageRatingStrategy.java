package com.akash.lld.foodordering.strategies;

import com.akash.lld.foodordering.models.Order;
import com.akash.lld.foodordering.models.Rating;
import com.akash.lld.foodordering.models.Restaurant;
import com.akash.lld.foodordering.observers.OrderObserver;

import java.util.HashMap;
import java.util.List;

public class AverageRatingStrategy implements RatingStrategy, OrderObserver {

    HashMap<String, HashMap<String, Rating>>  foodItemRestaurantMap;

    @Override
    public void update(Order order) {
        if(!foodItemRestaurantMap.containsKey(order.getFoodItemId())){
            foodItemRestaurantMap.put(order.getFoodItemId(), new HashMap<>());
        }
        HashMap<String, Rating> restaurantRatingMap = foodItemRestaurantMap.get(order.getFoodItemId());
        Rating rating = restaurantRatingMap.getOrDefault(order.getRestaurantId(), new Rating());
        rating.add(order.getRating());
        restaurantRatingMap.put(order.getRestaurantId(), rating);
    }

    @Override
    public List<String> getRestaurants(String foodItemId) {
        return foodItemRestaurantMap.get(foodItemId).keySet().stream().toList();
    }
}
