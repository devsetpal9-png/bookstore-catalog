package com.devsetpal.bookstore.service;

import com.devsetpal.bookstore.entity.User;

public interface UserService {
    void save(User user);
    User findByUsername(String username);
}
