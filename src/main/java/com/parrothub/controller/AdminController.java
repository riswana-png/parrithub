package com.parrothub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // ✅ correct import for Thymeleaf
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.parrothub.entity.Parrot;
import com.parrothub.entity.User;
import com.parrothub.repository.ParrotRepository;
import com.parrothub.repository.UserRepository;

@Controller
public class AdminController {

    @Autowired
    private UserRepository userRepo;

    // 🏠 Admin Dashboard
    @GetMapping("/admin/dashboard")
    public String showDashboard() {
    	return "admin_dashboard";// ✅ this is fine for now
    }

    // 👥 Buyers Page
    @GetMapping("/admin/buyer")
    public String viewBuyers(Model model) {
        List<User> buyers = userRepo.findByRoleIgnoreCase("buyer");
        System.out.println("Buyers count: " + buyers.size());
        buyers.forEach(b -> System.out.println(b.getUsername() + " - " + b.getRole()));
        model.addAttribute("buyers", buyers);
        return "admin-buyer";
    }
   // @GetMapping("/admin/seller")
   // public String showSellers(Model model) {
     //   List<User> sellers = userRepo.findByRoleIgnoreCase("Seller");
      //  model.addAttribute("sellers", sellers);
      //  return "admin-seller"; // ✅ matches the file name exactly
   // }
    @GetMapping("/admin/seller")
    public String viewSellers(Model model) {
        List<User> sellers = userRepo.findByRoleIgnoreCase("seller");
        model.addAttribute("sellers", sellers);
        return "admin-seller";
    }
    @Autowired
    private ParrotRepository parrotRepo;

    @GetMapping("/admin/parrots")
    public String showParrots(Model model) {
        List<Parrot> parrots = parrotRepo.findAll(); // ✅ use the object, not the class name
        model.addAttribute("parrots", parrots);
        return "admin-parrot"; // ✅ must match HTML file name
    }

}



