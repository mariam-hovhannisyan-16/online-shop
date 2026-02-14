package com.example.onlineshop.service;

import com.example.onlineshop.model.Product;
import com.example.onlineshop.model.Category;
import java.util.List;
import java.util.Optional;

public interface ProductService {

    Product save(Product product);

    List<Product> findAll();

    Optional<Product> findById(int id);

    void deleteById(int id);

    List<Product> findByCategory(Category category);
}