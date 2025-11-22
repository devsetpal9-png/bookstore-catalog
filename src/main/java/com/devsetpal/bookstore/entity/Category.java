package com.devsetpal.bookstore.entity;

import jakarta.persistence.*;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data; // Using Lombok for boilerplate code
import lombok.NoArgsConstructor;

@Entity
@Table(name = "category")
@Data // Generates getters, setters, equals, hashCode, and toString
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Corresponds to category_id

    @Column(name = "name", unique = true, nullable = false)
    private String name;

    // Defines the One-to-Many relationship with Product
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Product> products; // List of products in this category

    public Category(Object o, String fiction) {
    }

    // Standard constructor, omit if using Lombok's @NoArgsConstructor / @AllArgsConstructor
}
