package com.devsetpal.bookstore.service;

import com.devsetpal.bookstore.entity.Category;
import com.devsetpal.bookstore.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // --- R: Read (Find All) ---
    public List<Category> findAllCategories() {
        return categoryRepository.findAll();
    }

    // --- R: Read (Find By ID) ---
    public Category findCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
    }

    // --- C & U: Create or Update ---
    public void saveCategory(Category category) {
        categoryRepository.save(category);
    }

    // --- D: Delete ---
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}
