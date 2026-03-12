package com.parrothub.controller;

import com.parrothub.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    // Checkout & create order
    @GetMapping("/buyer/order/create/{userId}")
    public String createOrder(@PathVariable Long userId, RedirectAttributes redirectAttributes) {
        orderService.createOrder(userId);
        redirectAttributes.addFlashAttribute("message", "Order placed successfully!");
        return "redirect:/buyer/orders/" + userId;
    }

    // Show user's orders
    @GetMapping("/buyer/orders/{userId}")
    public String viewOrders(@PathVariable Long userId, org.springframework.ui.Model model) {
        model.addAttribute("orders", orderService.getOrdersByUserId(userId));
        return "orders"; // Thymeleaf template: orders.html
    }
}
