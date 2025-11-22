package com.devsetpal.bookstore.service;

import com.devsetpal.bookstore.entity.Product;
import com.devsetpal.bookstore.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

// ProductServiceImpl.java
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    // Dependency Injection
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> searchProducts(String keyword) {
        return List.of();
    }

    @Override
    public Product findProductById(Long id) {
        return null;
    }

    @Override
    public void saveProduct(Product product) {

    }
    public void deleteProduct(Long id) {
        // Implement logic to delete a product by ID
    }


}
