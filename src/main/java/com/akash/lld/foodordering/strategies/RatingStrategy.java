package com.akash.lld.foodordering.strategies;

import java.util.List;

public interface RatingStrategy {
    List<String> getRestaurants(String foodItemId);
}
