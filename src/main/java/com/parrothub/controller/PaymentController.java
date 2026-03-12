package com.parrothub.controller;

import com.parrothub.entity.Order;
import com.parrothub.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PaymentController {

    @Autowired
    private OrderRepository orderRepository;

    // 🟢 Show the payment page
    @GetMapping("/payment/{orderId}")
    public String showPaymentPage(@PathVariable Long orderId, Model model) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) {
            model.addAttribute("error", "Order not found!");
            return "error";
        }
        model.addAttribute("order", order);
        return "payment_page";
    }

    // 🟢 Handle the payment form submission
    @PostMapping("/payment-success")
    public String paymentSuccess(
            @RequestParam("orderId") Long orderId,
            @RequestParam(required = false, defaultValue = "0") double amount,
            @RequestParam("paymentMethod") String paymentMethod,
            Model model) {

        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) {
            model.addAttribute("error", "Invalid order ID!");
            return "error";
        }

        // ✅ Update order status after payment
        order.setStatus(com.parrothub.entity.OrderStatus.CONFIRMED);
        orderRepository.save(order);

        model.addAttribute("order", order);
        model.addAttribute("paymentMethod", paymentMethod);
        model.addAttribute("amount", amount);

        return "payment_success";
    }
}
