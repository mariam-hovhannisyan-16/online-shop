package com.example.onlineshop.service;

import com.example.onlineshop.model.Comment;
import com.example.onlineshop.model.Product;
import java.util.List;

public interface CommentService {

    Comment save(Comment comment);

    List<Comment> findByProduct(Product product);

}