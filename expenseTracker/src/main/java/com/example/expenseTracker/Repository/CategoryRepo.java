package com.example.expenseTracker.Repository;

import com.example.expenseTracker.model.Category;
import com.example.expenseTracker.model.ExpenseModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepo  extends JpaRepository<Category, Long> {
    Category findByName(String name);
    @Query("SELECT e FROM ExpenseModel e WHERE e.category.id = :categoryId")
    List<ExpenseModel> findByCategoryId(@Param("categoryId") Long categoryId);

    // Filter by category ID + month + year
    @Query("SELECT e FROM ExpenseModel e WHERE e.category.id = :categoryId AND MONTH(e.date) = :month AND YEAR(e.date) = :year")
    List<ExpenseModel> findByCategoryIdAndMonthAndYear(@Param("categoryId") Long categoryId,
                                                       @Param("month") int month,
                                                       @Param("year") int year);
}
