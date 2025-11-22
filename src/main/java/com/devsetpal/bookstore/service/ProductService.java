package com.devsetpal.bookstore.service;

import com.devsetpal.bookstore.entity.Product;

import java.util.List;

// ProductService.java (Interface)
public interface ProductService {
    List<Product> findAllProducts();
    List<Product> searchProducts(String keyword);
    Product findProductById(Long id);
    void saveProduct(Product product); // For Admin
    void deleteProduct(Long id);
}
