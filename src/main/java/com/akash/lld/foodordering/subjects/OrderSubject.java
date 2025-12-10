package com.akash.lld.foodordering.subjects;

import com.akash.lld.foodordering.models.Order;
import com.akash.lld.foodordering.observers.OrderObserver;

public interface OrderSubject {
    void addObserver(OrderObserver observer);
    void removeObserver(OrderObserver observer);
    void notifyAll(Order order);
}
