package com.foodbridge.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Page Controller - Serves JSP Views
 * 
 * All page URLs start with /pages
 * Example: /pages/login, /pages/donor/dashboard
 */
@Controller
@RequestMapping("/pages")
public class PageController {

    // ================= PUBLIC PAGES =================

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/register")
    public String register() {
        return "auth/register";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    // ================= DONOR PAGES =================

    @GetMapping("/donor/dashboard")
    public String donorDashboard() {
        return "donor/dashboard";
    }

    @GetMapping("/donor/create-donation")
    public String createDonation() {
        return "donor/create-donation";
    }

    @GetMapping("/donor/my-donations")
    public String myDonations() {
        return "donor/my-donations";
    }

    @GetMapping("/donor/verify-otp")
    public String verifyOtp() {
        return "donor/verify-otp";
    }

    // ================= RECEIVER PAGES =================

    @GetMapping("/receiver/dashboard")
    public String receiverDashboard() {
        return "receiver/dashboard";
    }

    @GetMapping("/receiver/available-donations")
    public String availableDonations() {
        return "receiver/available-donations";
    }

    @GetMapping("/receiver/my-claims")
    public String myClaims() {
        return "receiver/my-claims";
    }

    // ================= ADMIN PAGES =================

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin/dashboard";
    }

    @GetMapping("/admin/users")
    public String adminUsers() {
        return "admin/users";
    }

    @GetMapping("/admin/donations")
    public String adminDonations() {
        return "admin/donations";
    }

    @GetMapping("/admin/claims")
    public String adminClaims() {
        return "admin/claims";
    }
}