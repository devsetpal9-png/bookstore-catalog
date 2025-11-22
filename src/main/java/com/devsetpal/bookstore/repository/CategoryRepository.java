package com.devsetpal.bookstore.repository;

import com.devsetpal.bookstore.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Basic CRUD inherited. No custom methods needed yet.

    // You could add a method like:
    // Optional<Category> findByName(String name);
}
