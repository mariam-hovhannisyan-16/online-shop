package com.example.onlineshop.service;

import com.example.onlineshop.model.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryService {

    Category save(Category category);

    List<Category> findAll();

    Optional<Category> findById(int id);

    void deleteById(int id);
}