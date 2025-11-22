package com.devsetpal.bookstore.controller;

import com.devsetpal.bookstore.entity.Product;
import com.devsetpal.bookstore.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

// CatalogController.java
@Controller
public class CatalogController {

    private final ProductService productService;
    // Inject CartService and CategoryService here too

    public CatalogController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public String viewHomePage(Model model) {
        // Get data from the service layer
        List<Product> products = productService.findAllProducts();

        // Add data to the Model object
        model.addAttribute("products", products);

        // Return the name of the Thymeleaf template file
        return "index";
    }

    // Add methods for adding to cart, searching, etc.
}
