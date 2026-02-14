package com.example.onlineshop.controller;

import com.example.onlineshop.model.Category;
import com.example.onlineshop.model.Product;
import com.example.onlineshop.service.CategoryService;
import com.example.onlineshop.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;
    private final ProductService productService;

    public CategoryController(CategoryService categoryService,
                              ProductService productService){
        this.categoryService = categoryService;
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public String viewCategory(@PathVariable int id, Model model){
        Category category = categoryService.findById(id).orElseThrow();
        List<Product> products = productService.findByCategory(category);
        model.addAttribute("category", category);
        model.addAttribute("products", products);
        return "user/category-products";
    }
}