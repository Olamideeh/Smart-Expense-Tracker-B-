package com.olamide.smartexpensetracker.repository;

import com.olamide.smartexpensetracker.dto.CategorySummaryDto;
import com.olamide.smartexpensetracker.entity.Expense;
import com.olamide.smartexpensetracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface ExpenseRepository
        extends JpaRepository<Expense, Long>,
        JpaSpecificationExecutor<Expense> {

    @Query("""
        SELECT COUNT(e)
        FROM Expense e
        WHERE e.user = :user
        """)
    long countExpensesByUser(@Param("user") User user);


    @Query("""
        SELECT COALESCE(SUM(e.amount), 0)
        FROM Expense e
        WHERE e.user = :user
        """)
    BigDecimal sumAmountByUser(@Param("user") User user);


    @Query("""
        SELECT COALESCE(AVG(e.amount), 0)
        FROM Expense e
        WHERE e.user = :user
        """)
    BigDecimal averageAmountByUser(@Param("user") User user);


    @Query("""
        SELECT new com.olamide.smartexpensetracker.dto.CategorySummaryDto(
            e.category,
            SUM(e.amount)
        )
        FROM Expense e
        WHERE e.user = :user
        GROUP BY e.category
        ORDER BY SUM(e.amount) DESC
        """)
    List<CategorySummaryDto> getCategorySummary(
            @Param("user") User user
    );
}