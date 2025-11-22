package com.devsetpal.bookstore.controller;

import com.devsetpal.bookstore.entity.Product;
import com.devsetpal.bookstore.service.ProductService;
import com.devsetpal.bookstore.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/products")
// Note: You should secure this controller using Spring Security later (e.g., @PreAuthorize("hasRole('ADMIN')"))
public class AdminProductController {

    private final ProductService productService;
    private final CategoryService categoryService; // Assuming you have this service

    public AdminProductController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    // --- R: Read (List Products) ---
    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.findAllProducts());
        return "admin/product-list";
    }

    // --- C: Create (Show Form) ---
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.findAllCategories());
        return "admin/product-form";
    }

    // --- C & U: Create or Update (Process Form Submission) ---
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") Product product, RedirectAttributes redirectAttributes) {
        productService.saveProduct(product);
        redirectAttributes.addFlashAttribute("success", "Product saved successfully!");
        return "redirect:/admin/products";
    }

    // --- U: Update (Show Edit Form) ---
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Product product = productService.findProductById(id);
            model.addAttribute("product", product);
            model.addAttribute("categories", categoryService.findAllCategories());
            return "admin/product-form";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Product not found.");
            return "redirect:/admin/products";
        }
    }

    // --- D: Delete ---
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            productService.deleteProduct(id);
            redirectAttributes.addFlashAttribute("success", "Product deleted successfully!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting product.");
        }
        return "redirect:/admin/products";
    }
}
