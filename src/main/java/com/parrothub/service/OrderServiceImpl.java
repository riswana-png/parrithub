package com.parrothub.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parrothub.entity.Order;
import com.parrothub.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository; // ✅ no static, no final

    @Override
    public void createOrder(Long buyerId) {
        // TODO: Add logic to create order
    }

    @Override
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByBuyerId(userId);
    }

    @Override
    public void purchaseParrot(Long parrotId, int quantity, Long userId) {
        // TODO: Logic for buying a parrot directly
    }

    @Override
    public void saveOrder(Order order) {
        System.out.println("OrderRepository injected? " + (orderRepository != null));
        orderRepository.save(order);
    }

    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }
}
