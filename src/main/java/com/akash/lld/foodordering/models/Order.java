package com.akash.lld.foodordering.models;

public class Order {
    String orderId;
    String restaurantId;
    String foodItemId;
    int rating;

    public Order(String orderId, String restaurantId, String foodItemId){
        this.orderId = orderId;
        this.restaurantId = restaurantId;
        this.foodItemId = foodItemId;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public String getFoodItemId() {
        return foodItemId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}
