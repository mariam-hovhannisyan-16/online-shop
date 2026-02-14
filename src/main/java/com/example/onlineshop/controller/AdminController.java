package com.example.onlineshop.controller;

import com.example.onlineshop.model.User;
import com.example.onlineshop.model.Category;
import com.example.onlineshop.service.UserService;
import com.example.onlineshop.service.CategoryService;
import com.example.onlineshop.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final CategoryService categoryService;
    private final ProductService productService;

    public AdminController(UserService userService,
                           CategoryService categoryService,
                           ProductService productService){
        this.userService = userService;
        this.categoryService = categoryService;
        this.productService = productService;
    }

    @GetMapping("/home")
    public String adminHome(Model model){
        model.addAttribute("users", userService.findAll());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("products", productService.findAll());
        return "admin/home";
    }

    // Users CRUD
    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable int id){
        userService.deleteById(id);
        return "redirect:/admin/home";
    }

    @GetMapping("/users/edit/{id}")
    public String editUserForm(@PathVariable int id, Model model){
        User user = userService.findById(id).orElseThrow();
        model.addAttribute("user", user);
        return "admin/edit-user";
    }

    @PostMapping("/users/edit")
    public String editUserSubmit(@ModelAttribute User user){
        userService.updateUser(user.getId(), user);
        return "redirect:/admin/home";
    }

    // Categories CRUD
    @GetMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable int id){
        categoryService.deleteById(id);
        return "redirect:/admin/home";
    }

    @PostMapping("/categories/add")
    public String addCategory(@ModelAttribute Category category){
        categoryService.save(category);
        return "redirect:/admin/home";
    }
}