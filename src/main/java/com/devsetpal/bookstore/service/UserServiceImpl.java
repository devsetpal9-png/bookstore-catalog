package com.devsetpal.bookstore.service;

import com.devsetpal.bookstore.entity.User;
import com.devsetpal.bookstore.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor Injection
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void save(User user) {
        // Core business logic: Encode the password before saving!
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // Set new users as regular users by default
        user.setIsAdmin(false);
        userRepository.save(user);
    }

    @Override
    public User findByUsername(String username) {
        // Use Optional from the repository for safer handling
        Optional<User> user = userRepository.findByUsername(username);
        return user.orElse(null);
    }
}
