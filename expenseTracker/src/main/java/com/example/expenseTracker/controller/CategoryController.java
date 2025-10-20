package com.example.expenseTracker.controller;

import com.example.expenseTracker.model.Category;
import com.example.expenseTracker.model.ExpenseModel;
import com.example.expenseTracker.service.CategoryService;
import com.example.expenseTracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @Autowired
     ExpenseService service1;

    // Get all categories
    @GetMapping
    public List<Category> getAllCategories() {
        return service.getAllCategories();
    }

    // Get category by ID
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        return service.getCategoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/filter")
    public List<ExpenseModel> filterExpenses(
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        if (categoryId != null && date != null)
            return service.getByCategory(categoryId).stream()
                    .filter(e -> e.getDate().equals(date))
                    .toList();

        else if (categoryId != null && month != null && year != null)
            return service.getByCategoryAndMonthAndYear(categoryId, month, year);

        else if (categoryId != null)
            return service.getByCategory(categoryId);
        else
            return service1.getAllExpenses();
    }
    // Create new category
    @PostMapping
    public Category createCategory(@RequestBody Category category) {
        return service.createCategory(category);
    }

    // Update category
    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable Long id, @RequestBody Category category) {
        return service.updateCategory(id, category);
    }

    // Delete category
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        service.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}
