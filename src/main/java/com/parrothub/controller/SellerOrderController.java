package com.parrothub.controller;

import com.parrothub.entity.Order;
import com.parrothub.entity.User;
import com.parrothub.repository.OrderRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/seller")
public class SellerOrderController {

    @Autowired
    private OrderRepository orderRepo;
 
    @GetMapping("/dashboard")
    public String sellerDashboard(HttpSession session, RedirectAttributes redirectAttributes) {
        User seller = (User) session.getAttribute("loggedInUser");
        if (seller == null || !"SELLER".equalsIgnoreCase(seller.getRole())) {
            redirectAttributes.addFlashAttribute("error", "Please login first!");
            return "redirect:/login";
        }
        return "seller_dashboard";
    }

    // ✅ View Orders for the logged-in seller
    @GetMapping("/orders/view")
    public String viewOrders(HttpSession session, Model model) {
        User seller = (User) session.getAttribute("loggedInUser");
        if (seller == null) {
            return "redirect:/login";
        }

        List<Order> orders = orderRepo.findBySeller(seller);
        model.addAttribute("orders", orders);
        model.addAttribute("seller", seller);

        return "seller-orders"; // ✅ HTML page name
    }
}
