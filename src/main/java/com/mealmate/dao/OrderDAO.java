package com.mealmate.dao;

import java.util.List;

import com.mealmate.model.Order;
import com.mealmate.model.OrderItem;

public interface OrderDAO {

    int addOrder(Order order);

    void addOrderItems(
            int orderId,
            List<OrderItem> orderItems);

}