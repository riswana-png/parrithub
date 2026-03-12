package com.parrothub.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.parrothub.entity.Order;
import com.parrothub.entity.OrderStatus;
import com.parrothub.entity.Parrot;
import com.parrothub.entity.User;
import com.parrothub.service.OrderService;
import com.parrothub.service.ParrotService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/buyer")
public class BuyerController {

    @Autowired
    private ParrotService parrotService;

    @Autowired
    private OrderService orderService;

    // ✅ Buyer Dashboard
    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session,
                                Model model,
                                RedirectAttributes redirectAttributes) {

        User buyer = (User) session.getAttribute("loggedInUser");

        if (buyer == null) {
            redirectAttributes.addFlashAttribute("error", "Please login first!");
            return "redirect:/login";
        }

        model.addAttribute("buyer", buyer);
        model.addAttribute("parrots", parrotService.getAllParrots());
        return "buyer_dashboard";
    }

    // ✅ View all parrots
    @GetMapping("/parrots")
    public String viewParrots(@SessionAttribute(name = "loggedInUser", required = false) User buyer,
                              Model model,
                              RedirectAttributes redirectAttributes) {

        if (buyer == null) {
            redirectAttributes.addFlashAttribute("error", "Please login first!");
            return "redirect:/login";
        }

        model.addAttribute("buyer", buyer);
        model.addAttribute("parrots", parrotService.getAllParrots());
        return "buyer_parrots";
    }

    // ✅ Buy a specific parrot
    @GetMapping("/buy/{parrotId}")
    public String buyParrot(@PathVariable Long parrotId,
                            Model model,
                            @SessionAttribute(name = "loggedInUser", required = false) User buyer,
                            RedirectAttributes redirectAttributes) {

        if (buyer == null) {
            redirectAttributes.addFlashAttribute("error", "Please login first!");
            return "redirect:/login";
        }

        Parrot parrot = parrotService.getParrotById(parrotId);
        if (parrot == null) {
            redirectAttributes.addFlashAttribute("error", "Parrot not found!");
            return "redirect:/buyer/dashboard";
        }

        model.addAttribute("buyer", buyer);
        model.addAttribute("parrot", parrot);
        return "buyer_buy";
    }

    // ✅ Confirm Purchase (GET)
    @GetMapping("/confirm-purchase")
    public String showConfirmPurchasePage() {
        System.out.println("✅ Confirm Purchase GET Mapping Triggered");
        return "payment_page";
    }

    // ✅ Confirm Purchase (POST)
    @PostMapping("/confirm-purchase")
    public String confirmPurchase(@RequestParam Long parrotId,
                                  @RequestParam int quantity,
                                  @SessionAttribute("loggedInUser") User buyer,
                                  RedirectAttributes redirectAttributes) {

        Parrot parrot = parrotService.getParrotById(parrotId);
        if (parrot == null) {
            redirectAttributes.addFlashAttribute("error", "Parrot not found!");
            return "redirect:/buyer/dashboard";
        }

        // ✅ Calculate total price
        double totalPrice = parrot.getPrice() * quantity;

        // ✅ Create and save order
        Order order = new Order();
        order.setBuyer(buyer);
        order.setParrot(parrot);
        order.setQuantity(quantity);
        order.setTotalPrice(totalPrice);
        order.setStatus(OrderStatus.PENDING);
        order.setOrderTime(LocalDateTime.now());

        System.out.println("🔥 Before saving order: " + order);

        // ✅ Save order so ID is generated (ensure repository is injected)
        orderService.saveOrder(order);

        System.out.println("✅ After saving order, ID: " + order.getId());

        // ✅ Redirect to payment page for this order
        return "redirect:/buyer/payment/" + order.getId();
    }

    // ✅ Payment Page
    @GetMapping("/payment/{orderId}")
    public String showPaymentPage(@PathVariable Long orderId,
                                  @SessionAttribute("loggedInUser") User buyer,
                                  Model model) {

        Order order = orderService.getOrderById(orderId);
        if (order == null) {
            model.addAttribute("error", "Order not found!");
            return "buyer_dashboard";
        }

        model.addAttribute("order", order);
        model.addAttribute("buyer", buyer);

        return "payment_page"; // ✅ Thymeleaf file name
    }
}
