package com.example.onlineshop.impl;

import com.example.onlineshop.model.Comment;
import com.example.onlineshop.model.Product;
import com.example.onlineshop.repository.CommentRepository;
import com.example.onlineshop.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Override
    public Comment save(Comment comment){
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> findByProduct(Product product){
        return commentRepository.findByProduct(product);
    }
}