package com.olamide.smartexpensetracker.specification;

import com.olamide.smartexpensetracker.entity.Expense;
import com.olamide.smartexpensetracker.entity.User;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ExpenseSpecification {

    public static Specification<Expense> hasUser(User user) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("user"), user);
    }

    public static Specification<Expense> hasCategory(String category) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("category"), category);
    }

    public static Specification<Expense> expenseDateBetween(
            LocalDate startDate,
            LocalDate endDate) {

        return (root, query, criteriaBuilder) ->
                criteriaBuilder.between(
                        root.get("expenseDate"),
                        startDate,
                        endDate
                );
    }

    public static Specification<Expense> amountBetween(
            BigDecimal minAmount,
            BigDecimal maxAmount) {

        return (root, query, criteriaBuilder) ->
                criteriaBuilder.between(
                        root.get("amount"),
                        minAmount,
                        maxAmount
                );
    }
}