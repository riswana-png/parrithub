package com.parrothub.service;

import java.util.List;
import com.parrothub.entity.Order;

public interface OrderService {

    void createOrder(Long buyerId);

    List<Order> getOrdersByUserId(Long userId);

    void purchaseParrot(Long parrotId, int quantity, Long userId);

    void saveOrder(Order order);

    Order getOrderById(Long id);
}
