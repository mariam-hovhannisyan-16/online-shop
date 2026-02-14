package com.example.onlineshop.service;

import com.example.onlineshop.model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User save(User user);

    Optional<User> findByEmail(String email);

    List<User> findAll();

    Optional<User> findById(int id);

    void deleteById(int id);

    User updateUser(int id, User updatedUser);
}