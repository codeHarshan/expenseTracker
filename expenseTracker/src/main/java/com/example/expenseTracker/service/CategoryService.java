package com.example.expenseTracker.service;

import com.example.expenseTracker.model.Category;
import com.example.expenseTracker.Repository.CategoryRepo;
import com.example.expenseTracker.model.ExpenseModel;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepo repository;

    public CategoryService(CategoryRepo repository) {
        this.repository = repository;
    }

    // Get all categories
    public List<Category> getAllCategories() {
        return repository.findAll();
    }

    // Get a category by ID
    public Optional<Category> getCategoryById(Long id) {
        return repository.findById(id);
    }

    // Create a new category
    public Category createCategory(Category category) {
        return repository.save(category);
    }

    // Update an existing category
    public Category updateCategory(Long id, Category updatedCategory) {
        return repository.findById(id).map(category -> {
            category.setName(updatedCategory.getName());
            return repository.save(category);
        }).orElseThrow(() -> new RuntimeException("Category not found with id " + id));
    }

    // Delete a category
    public void deleteCategory(Long id) {
        repository.deleteById(id);
    }


    public List<ExpenseModel> getByCategory(Long categoryId) {
        return repository.findByCategoryId(categoryId);
    }

    public List<ExpenseModel> getByCategoryAndMonthAndYear(Long categoryId, int month, int year) {
        return repository.findByCategoryIdAndMonthAndYear(categoryId, month, year);
    }
}
