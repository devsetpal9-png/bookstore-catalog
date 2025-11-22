package com.devsetpal.bookstore.controller;

import com.devsetpal.bookstore.entity.Category;
import com.devsetpal.bookstore.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/categories")
public class AdminCategoryController {

    private final CategoryService categoryService;

    public AdminCategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // --- R: Read (List Categories) ---
    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.findAllCategories());
        model.addAttribute("category", new Category()); // For the inline add form
        return "admin/category-list";
    }

    // --- C & U: Create or Update (Process Form Submission) ---
    @PostMapping("/save")
    public String saveCategory(@ModelAttribute("category") Category category, RedirectAttributes redirectAttributes) {
        categoryService.saveCategory(category);
        redirectAttributes.addFlashAttribute("success", "Category saved successfully!");
        return "redirect:/admin/categories";
    }

    // --- U: Update (Get Data for Form) ---
    // This is often handled via JavaScript or a separate form, but we'll use a redirect for simplicity
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Category category = categoryService.findCategoryById(id);
            model.addAttribute("category", category);
            // Reuse the list view to display the form for editing
            model.addAttribute("categories", categoryService.findAllCategories());
            return "admin/category-list";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Category not found.");
            return "redirect:/admin/categories";
        }
    }

    // --- D: Delete ---
    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            categoryService.deleteCategory(id);
            redirectAttributes.addFlashAttribute("success", "Category deleted successfully!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting category.");
        }
        return "redirect:/admin/categories";
    }
}