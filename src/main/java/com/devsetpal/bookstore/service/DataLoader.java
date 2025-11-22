package com.devsetpal.bookstore.service;

import com.devsetpal.bookstore.entity.Category;
import com.devsetpal.bookstore.entity.Product;
import com.devsetpal.bookstore.repository.CategoryRepository;
import com.devsetpal.bookstore.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public DataLoader(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepository.count() == 0) {

            // 1. Create Categories
            Category fiction = new Category(null, "Fiction");
            Category sciFi = new Category(null, "Science Fiction");
            Category programming = new Category(null, "Programming");

            categoryRepository.save(fiction);
            categoryRepository.save(sciFi);
            categoryRepository.save(programming);

            // 2. Create Products
            Product book1 = new Product(null, fiction, "The Midnight Library", "A book about second chances.", new BigDecimal("15.99"), 15);
            Product book2 = new Product(null, sciFi, "Dune", "A classic epic of intergalactic war and spice.", new BigDecimal("22.50"), 20);
            Product book3 = new Product(null, programming, "Clean Code", "A practical handbook on software craftsmanship.", new BigDecimal("45.00"), 10);

            productRepository.save(book1);
            productRepository.save(book2);
            productRepository.save(book3);

            System.out.println("--- Database Seeded with 3 Categories and 3 Products ---");
        }
    }
}
