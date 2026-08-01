package com.olamide.smartexpensetracker.service;

import com.olamide.smartexpensetracker.dto.ExpenseRequestDto;
import com.olamide.smartexpensetracker.dto.ExpenseResponseDto;

import java.util.List;

public interface ExpenseService {

    ExpenseResponseDto createExpense(ExpenseRequestDto request);

    List<ExpenseResponseDto> getAllExpenses();

    ExpenseResponseDto getExpenseById(Long id);

    ExpenseResponseDto updateExpense(Long id, ExpenseRequestDto request);

    void deleteExpense(Long id);
}