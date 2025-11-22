package com.devsetpal.bookstore.config;

import com.devsetpal.bookstore.entity.Category;
import com.devsetpal.bookstore.entity.Product;
import com.devsetpal.bookstore.entity.User;
import com.devsetpal.bookstore.repository.CategoryRepository;
import com.devsetpal.bookstore.repository.ProductRepository;
import com.devsetpal.bookstore.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // Required for saving user password

    // Constructor Injection of all necessary components
    public DataInitializer(CategoryRepository categoryRepository,
                           ProductRepository productRepository,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Only run if the database is empty (optional check)
        if (categoryRepository.count() == 0) {

            // --- 1. Create Categories ---
            Category fiction = new Category();
            fiction.setName("Fiction");

            Category nonFiction = new Category();
            nonFiction.setName("Non-Fiction");

            categoryRepository.saveAll(Arrays.asList(fiction, nonFiction));

            // --- 2. Create Products ---
            Product product1 = new Product();
            product1.setName("The Great Gatsby");
            product1.setDescription("Classic novel about the Jazz Age.");
            product1.setPrice(new BigDecimal("12.99"));
            product1.setStockQuantity(50);
            product1.setCategory(fiction); // Assign the category

            Product product2 = new Product();
            product2.setName("Sapiens: A Brief History of Humankind");
            product2.setDescription("A compelling exploration of human history.");
            product2.setPrice(new BigDecimal("18.50"));
            product2.setStockQuantity(30);
            product2.setCategory(nonFiction); // Assign the category

            productRepository.saveAll(Arrays.asList(product1, product2));
        }

        // --- 3. Create Admin User (Always necessary for testing security) ---
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            // IMPORTANT: Hash the password before saving!
            admin.setPassword(passwordEncoder.encode("password"));
            admin.setEmail("admin@bookstore.com");
            admin.setIsAdmin(true);
            userRepository.save(admin);
        }

        // --- 4. Create Regular User ---
        if (userRepository.findByUsername("user").isEmpty()) {
            User regularUser = new User();
            regularUser.setUsername("user");
            // Hash the password
            regularUser.setPassword(passwordEncoder.encode("password"));
            regularUser.setEmail("user@bookstore.com");
            regularUser.setIsAdmin(false); // Default is false
            userRepository.save(regularUser);
        }
    }
}
