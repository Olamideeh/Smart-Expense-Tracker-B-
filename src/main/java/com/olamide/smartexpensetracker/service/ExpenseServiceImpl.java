package com.olamide.smartexpensetracker.service;

import com.olamide.smartexpensetracker.dto.ExpenseRequestDto;
import com.olamide.smartexpensetracker.dto.ExpenseResponseDto;
import com.olamide.smartexpensetracker.repository.ExpenseRepository;
import com.olamide.smartexpensetracker.service.ExpenseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Override
    public ExpenseResponseDto createExpense(ExpenseRequestDto request) {
        return null;
    }

    @Override
    public List<ExpenseResponseDto> getAllExpenses() {
        return null;
    }

    @Override
    public ExpenseResponseDto getExpenseById(Long id) {
        return null;
    }

    @Override
    public ExpenseResponseDto updateExpense(Long id, ExpenseRequestDto request) {
        return null;
    }

    @Override
    public void deleteExpense(Long id) {

    }
}