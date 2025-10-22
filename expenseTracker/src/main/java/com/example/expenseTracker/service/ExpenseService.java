package com.example.expenseTracker.service;

import com.example.expenseTracker.model.ExpenseModel;
import com.example.expenseTracker.Repository.ExpenseRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    private final ExpenseRepo repository;

    public ExpenseService(ExpenseRepo repository) {
        this.repository = repository;
    }

    public List<ExpenseModel> getAllExpenses() {
        return repository.findAll();
    }


    public ExpenseModel createExpense(ExpenseModel expense) {
        return repository.save(expense);
    }

    public ExpenseModel updateExpense(long id, ExpenseModel updatedExpense) {
        return repository.findById(id).map(expense -> {
            expense.setAmount(updatedExpense.getAmount());
            expense.setDescription(updatedExpense.getDescription());
            expense.setCategory(updatedExpense.getCategory());
            return repository.save(expense);
        }).orElseThrow(() -> new RuntimeException("Expense not found with id " + id));
    }

    public void deleteExpense(long id) {
        repository.deleteById(id);
    }
    public List<ExpenseModel> getByDate(LocalDate date) {
        return repository.findByDate(date);
    }

    // ✅ Filter by month and year
    public List<ExpenseModel> getByMonthAndYear(int month, int year) {
        return repository.findByMonthAndYear(month, year);
    }

    // ✅ Filter by year only
    public List<ExpenseModel> getByYear(int year) {
        return repository.findByYear(year);
    }

    
}
