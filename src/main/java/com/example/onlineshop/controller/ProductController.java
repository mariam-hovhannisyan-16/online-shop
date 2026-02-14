package com.example.onlineshop.controller;

import com.example.onlineshop.model.Product;
import com.example.onlineshop.model.Comment;
import com.example.onlineshop.model.User;
import com.example.onlineshop.service.ProductService;
import com.example.onlineshop.service.CommentService;
import com.example.onlineshop.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;
    private final CommentService commentService;
    private final UserService userService;

    public ProductController(ProductService productService, CommentService commentService, UserService userService){
        this.productService = productService;
        this.commentService = commentService;
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public String productDetails(@PathVariable int id, Model model){
        Product product = productService.findById(id).orElseThrow();
        List<Comment> comments = commentService.findByProduct(product);
        model.addAttribute("product", product);
        model.addAttribute("comments", comments);
        return "user/product-details";
    }

    @PostMapping("/{id}/comment")
    public String addComment(@PathVariable int id, @RequestParam String text, Principal principal){
        Product product = productService.findById(id).orElseThrow();
        User user = userService.findByEmail(principal.getName()).orElseThrow();
        Comment comment = new Comment();
        comment.setComment(text);
        comment.setProduct(product);
        comment.setUser(user);
        commentService.save(comment);
        return "redirect:/products/" + id;
    }
}