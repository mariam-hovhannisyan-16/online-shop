package com.example.onlineshop.controller;

import com.example.onlineshop.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserController {

    private final CategoryService categoryService;

    public UserController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    @GetMapping("/home")
    public String userHome(Model model){
        model.addAttribute("categories", categoryService.findAll());
        return "user/home";
    }
}