package com.akash.lld.foodordering.observers;

import com.akash.lld.foodordering.models.Order;

public interface OrderObserver {
   void update(Order order);
}
