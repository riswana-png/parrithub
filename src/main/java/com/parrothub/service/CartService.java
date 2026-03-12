package com.parrothub.service;

import com.parrothub.entity.Cart;

import java.util.List;

public interface CartService {

    void addParrotToCart(Long buyerId, Long parrotId);

    List<Cart> getCartByBuyerId(Long buyerId);

    void clearCart(Long buyerId);

    boolean processPayment(Long buyerId);
}
