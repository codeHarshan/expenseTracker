package com.example.expenseTracker.Repository;

import com.example.expenseTracker.model.ExpenseModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepo  extends JpaRepository<ExpenseModel, Long> {


        List<ExpenseModel> findByDate(LocalDate date);

        @Query("SELECT e FROM ExpenseModel e WHERE MONTH(e.date) = :month AND YEAR(e.date) = :year")
        List<ExpenseModel> findByMonthAndYear(@Param("month") int month, @Param("year") int year);

    @Query("SELECT e FROM ExpenseModel e WHERE YEAR(e.date) = :year")
    List<ExpenseModel> findByYear(@Param("year") int year);

    @Query("SELECT e FROM ExpenseModel e WHERE e.category.id = :categoryId AND MONTH(e.date) = :month AND YEAR(e.date) = :year")
    List<ExpenseModel> findByCategoryIdAndMonthAndYear(@Param("categoryId") Long categoryId,
                                                       @Param("month") int month,
                                                       @Param("year") int year);
    @Query("SELECT e FROM ExpenseModel e WHERE e.category.id = :categoryId")
    List<ExpenseModel> findByCategoryId(@Param("categoryId") Long categoryId);



}
