package com.akash.lld.foodordering.manager;

import com.akash.lld.foodordering.models.Order;
import com.akash.lld.foodordering.observers.OrderObserver;
import com.akash.lld.foodordering.subjects.OrderSubject;

import java.util.ArrayList;
import java.util.HashMap;

public class OrderManager implements OrderSubject {

    ArrayList<OrderObserver> orderObservers;
    HashMap<String, Order> orderMap;

    @Override
    public void addObserver(OrderObserver orderObserver) {
        orderObservers.add(orderObserver);
    }

    @Override
    public void removeObserver(OrderObserver orderObserver) {
        orderObservers.remove(orderObserver);
    }

    @Override
    public void notifyAll(Order order) {
        for(OrderObserver orderObserver : orderObservers){
            orderObserver.update(order);
        }
    }

    public Order orderFood(String foodItemId, String restaurantId){
        Order order = new Order(foodItemId+"-"+restaurantId, restaurantId, foodItemId);
        orderMap.put(order.getOrderId(), order);
        return order;
    }

    public void rateOrder(Order order, int rating){
        orderMap.get(order.getOrderId()).setRating(rating);
        notifyAll(order);
    }
}
