package com.olamide.smartexpensetracker.service;
import com.olamide.smartexpensetracker.dto.ExpenseSummaryDto;
import com.olamide.smartexpensetracker.dto.CategorySummaryDto;

import com.olamide.smartexpensetracker.dto.ExpenseRequestDto;
import com.olamide.smartexpensetracker.dto.ExpenseResponseDto;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseService {

    ExpenseResponseDto createExpense(ExpenseRequestDto request);

    Page<ExpenseResponseDto> getAllExpenses(
            int page,
            int size,
            String sortBy,
            String direction,
            String category,
            LocalDate startDate,
            LocalDate endDate,
            BigDecimal minAmount,
            BigDecimal maxAmount
    );

    ExpenseResponseDto getExpenseById(Long id);

    ExpenseResponseDto updateExpense(Long id, ExpenseRequestDto request);

    ExpenseSummaryDto getExpenseSummary();

    List<CategorySummaryDto> getCategorySummary();

    void deleteExpense(Long id);


}