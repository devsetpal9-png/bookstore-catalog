package com.devsetpal.bookstore.repository;

import com.devsetpal.bookstore.entity.CartItem;
import com.devsetpal.bookstore.entity.Product;
import com.devsetpal.bookstore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    // Find all cart items associated with a specific user
    List<CartItem> findByUser(User user);

    // Find a specific item in a user's cart (used to check if item already exists)
    Optional<CartItem> findByUserAndProduct(User user, Product product);

    // Custom query to delete all cart items for a user (useful for "checkout")
    void deleteByUser(User user);

    List<CartItem> findAllByUser(User user);

    void deleteAllByUser(User user);
}
