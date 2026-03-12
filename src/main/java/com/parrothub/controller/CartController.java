package com.parrothub.controller;

import com.parrothub.entity.Cart;
import com.parrothub.entity.User;
import com.parrothub.service.CartService;
import com.parrothub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/buyer/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    /**
     * ✅ Add item to cart (via URL path variables)
     */
    @PostMapping("/add/{parrotId}/{userId}")
    public String addToCart(@PathVariable Long parrotId,
                            @PathVariable Long userId,
                            RedirectAttributes redirectAttributes) {
        try {
            cartService.addParrotToCart(userId, parrotId);
            redirectAttributes.addFlashAttribute("success", "Parrot added to cart!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Unable to add to cart: " + e.getMessage());
        }

        return "redirect:/buyer/cart/" + userId;
    }

    /**
     * ✅ View cart (using PathVariable instead of RequestParam)
     */
    @GetMapping("/{userId}")
    public String viewCart(@PathVariable Long userId, Model model) {
        if (userId == null || userId <= 0) {
            return "redirect:/buyer/dashboard";
        }

        User buyer = userService.getUserById(userId);
        if (buyer == null) {
            return "redirect:/buyer/dashboard";
        }

        List<Cart> cartItems = cartService.getCartByBuyerId(userId);
        double totalAmount = cartItems.stream()
                .mapToDouble(item -> item.getParrot().getPrice() * item.getQuantity())
                .sum();

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("buyer", buyer);
        model.addAttribute("totalAmount", totalAmount);

        return "buyer-cart";
    }

    /**
     * ✅ Clear cart
     */
    @PostMapping("/clear/{userId}")
    public String clearCart(@PathVariable Long userId, RedirectAttributes redirectAttributes) {
        cartService.clearCart(userId);
        redirectAttributes.addFlashAttribute("message", "Cart cleared!");
        return "redirect:/buyer/cart/" + userId;
    }

    /**
     * ✅ Pay Now (creates order and clears cart)
     */
    @PostMapping("/pay/{userId}")
    public String payNow(@PathVariable Long userId, RedirectAttributes redirectAttributes) {
        try {
            boolean success = cartService.processPayment(userId);
            if (success) {
                redirectAttributes.addFlashAttribute("success", "Payment successful!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Payment failed!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error during payment: " + e.getMessage());
        }

        return "redirect:/buyer/cart/" + userId;
    }
}
