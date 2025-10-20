package com.example.expenseTracker.controller;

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
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @Autowired
    CategoryService service1;

    @GetMapping
    public List<ExpenseModel> getAllExpenses() {
        return service.getAllExpenses();
    }

    @GetMapping("/filter")
    public List<ExpenseModel> filterExpenses(
            @RequestParam(required = false) Integer month,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        if (categoryId != null && date != null)
            return service1.getByCategory(categoryId).stream()
                    .filter(e -> e.getDate().equals(date))
                    .toList();

        else if (categoryId != null && month != null && year != null)
            return service1.getByCategoryAndMonthAndYear(categoryId, month, year);

        else if (categoryId != null)
            return service1.getByCategory(categoryId);

        else if (date != null)
            return service.getByDate(date);

        else if (month != null && year != null)
            return service.getByMonthAndYear(month, year);

        else if (year != null)
            return service.getByYear(year);

        else
            return service.getAllExpenses();
    }


    @PostMapping
    public ExpenseModel createExpense(@RequestBody ExpenseModel expense) {
        return service.createExpense(expense);
    }

    @PutMapping("/{id}")
    public ExpenseModel updateExpense(@PathVariable long id, @RequestBody ExpenseModel expense) {
        return service.updateExpense(id, expense);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable long id) {
        service.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}
