package com.devsetpal.bookstore.repository;

import com.devsetpal.bookstore.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Custom method: Spring Data JPA automatically generates the SQL
    // based on the method name. This will find products where the
    // name or description contains the search term (case-insensitive).
    List<Product> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String nameKeyword, String descriptionKeyword);
}
