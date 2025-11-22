package com.devsetpal.bookstore.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "app_user")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Corresponds to user_id

    @Column(name = "username", unique = true, nullable = false)
    private String username;

    // Hashed password will be stored here
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role = "USER"; // Default role

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "is_admin", nullable = false)
    private Boolean isAdmin = false;

    public User orElse(Object o) {
        return null;
    }

    // Note: We can add a One-to-Many relationship to CartItem later if needed.
}
