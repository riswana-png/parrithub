package com.parrothub.controller;

import com.parrothub.entity.User;
import com.parrothub.repository.UserRepository;
import com.parrothub.service.UserService;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepo;

    // Home page
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Show login form
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }
    @Autowired
    private UserService userService;  // ✅ must be here
    @PostMapping("/login")
    public String loginUser(@RequestParam String email,
                            @RequestParam String password,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {

        User user = userService.login(email, password); // ✅ instance method

        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "Invalid credentials!");
            return "redirect:/login";
        }

        session.setAttribute("loggedInUser", user);
        redirectAttributes.addFlashAttribute("success", "Welcome " + user.getUsername() + "!");

        if ("BUYER".equalsIgnoreCase(user.getRole())) {
        	return "redirect:/buyer/dashboard";

        } else if ("ADMIN".equalsIgnoreCase(user.getRole())) {
            return "redirect:/admin/dashboard";
        } else if ("SELLER".equalsIgnoreCase(user.getRole())) {
            return "redirect:/seller/dashboard";
        }

        return "redirect:/login";
    }

    // Show register form
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // Handle registration
    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user, Model model) {
        User existingUser = userRepo.findByEmail(user.getEmail());
        if (existingUser != null) {
            model.addAttribute("error", "Email already registered!");
            return "register";
        }
        userRepo.save(user);
        return "redirect:/login";
    }

    // Admin dashboard
   // @GetMapping("/admin/dashboard")
   // public String adminDashboard(HttpSession session, RedirectAttributes redirectAttributes) {
       // User admin = (User) session.getAttribute("loggedInUser");
       // if (admin == null || !"ADMIN".equalsIgnoreCase(admin.getRole())) {
         //   redirectAttributes.addFlashAttribute("error", "Please login first!");
          //  return "redirect:/login";
       // }
       // return "admin_dashboard";
   // }

   
   

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("success", "Logged out successfully!");
        return "redirect:/login";
    }

    // Simple test endpoint
    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "Controller is working!";
    }
}
