package com.parrothub.service;

import com.parrothub.entity.Cart;
import com.parrothub.entity.Order;
import com.parrothub.entity.OrderStatus;
import com.parrothub.entity.Parrot;
import com.parrothub.entity.User;
import com.parrothub.repository.CartRepository;
import com.parrothub.repository.OrderRepository;
import com.parrothub.repository.ParrotRepository;
import com.parrothub.repository.UserRepository;
import com.parrothub.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ParrotRepository parrotRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    /**
     * Add a parrot to the buyer's cart
     */
    @Override
    public void addParrotToCart(Long buyerId, Long parrotId) {
        User buyer = userRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        Parrot parrot = parrotRepository.findById(parrotId)
                .orElseThrow(() -> new RuntimeException("Parrot not found"));

        Cart cart = new Cart();
        cart.setBuyer(buyer);     // matches Cart entity
        cart.setParrot(parrot);
        cart.setQuantity(1);

        cartRepository.save(cart);
    }

    /**
     * Get all cart items for a specific buyer
     */
    @Override
    public List<Cart> getCartByBuyerId(Long buyerId) {
        User buyer = userRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        return cartRepository.findAllByBuyer(buyer);
    }

    /**
     * Clear all cart items for a buyer
     */
    @Override
    public void clearCart(Long buyerId) {
        User buyer = userRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        cartRepository.deleteAllByBuyer(buyer);
    }

    /**
     * Process payment: create orders for all cart items and clear cart
     */
    @Override
    public boolean processPayment(Long buyerId) {
        try {
            User buyer = userRepository.findById(buyerId)
                    .orElseThrow(() -> new RuntimeException("Buyer not found"));

            List<Cart> cartItems = cartRepository.findAllByBuyer(buyer);
            if (cartItems.isEmpty()) throw new RuntimeException("Cart is empty");

            // Create one Order per cart item
            for (Cart cart : cartItems) {
                Order order = new Order();
                order.setBuyer(buyer);
                order.setParrot(cart.getParrot());
                order.setQuantity(cart.getQuantity());
                order.setTotalPrice(cart.getParrot().getPrice() * cart.getQuantity());
                order.setStatus(OrderStatus.PAID);

                orderRepository.save(order);
            }

            // Clear cart after successful payment
            cartRepository.deleteAllByBuyer(buyer);

            return true;

        } catch (Exception e) {
            System.out.println("Payment error: " + e.getMessage());
            return false;
        }
    }
}
