package com.parrothub.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.parrothub.entity.Parrot;
import com.parrothub.entity.User;
import com.parrothub.repository.ParrotRepository;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/parrots")
public class ParrotController {

    @Autowired
    private ParrotRepository parrotRepo;

    // ✅ View all parrots (optional – for admin or public view)
    @GetMapping
    public String listParrots(Model model) {
        List<Parrot> parrots = parrotRepo.findAll();
        model.addAttribute("parrots", parrots);
        return "parrots"; // parrots.html
    }

    // ✅ Show Add Parrot Form (auto-fill seller)
    @GetMapping("/add")
    public String showAddParrotForm(Model model, HttpSession session) {
        User seller = (User) session.getAttribute("loggedInUser"); // Logged-in seller
        model.addAttribute("parrot", new Parrot());
        model.addAttribute("seller", seller);
        return "add-parrot"; // add-parrot.html (no dropdown)
    }

    // ✅ Save new parrot
    @PostMapping("/add")
    public String addParrot(@ModelAttribute("parrot") Parrot parrot,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        User seller = (User) session.getAttribute("loggedInUser");

        if (seller == null) {
            return "redirect:/login";
        }

        parrot.setSeller(seller);
        parrotRepo.save(parrot);

        redirectAttributes.addFlashAttribute("successMessage", "Parrot added successfully!");
        return "redirect:/seller/dashboard";
    }

    // ✅ View parrots added by logged-in seller
    @GetMapping("/seller/view")
    public String viewSellerParrots(Model model, HttpSession session) {
        User seller = (User) session.getAttribute("loggedInUser");

        if (seller == null) {
            return "redirect:/login";
        }

        List<Parrot> sellerParrots = parrotRepo.findBySellerId(seller.getId());
        model.addAttribute("parrots", sellerParrots);

        return "seller-view-parrots";
    }
}
