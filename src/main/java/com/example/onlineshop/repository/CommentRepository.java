package com.example.onlineshop.repository;

import com.example.onlineshop.model.Comment;
import com.example.onlineshop.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Integer> {

    List<Comment> findByProductId(int productId);

    List<Comment> findByProduct(Product product);
}
