package com.example.onlineshop.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/successLogin")
    public String successLogin(Authentication authentication) {

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        boolean isAdmin = userDetails.getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals("ADMIN"));

        if (isAdmin) {
            return "redirect:/admin/home";
        }

        return "redirect:/user/home";
    }

    // optional root redirect
    @GetMapping("/")
    public String root() {
        return "redirect:/login";
    }
}