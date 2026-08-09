package com.olamide.smartexpensetracker.service;

import com.olamide.smartexpensetracker.dto.BudgetRequestDto;
import com.olamide.smartexpensetracker.dto.BudgetResponseDto;

import java.util.List;

public interface BudgetService {

    BudgetResponseDto createBudget(BudgetRequestDto request);

    List<BudgetResponseDto> getAllBudgets();

    BudgetResponseDto getBudgetById(Long id);

    BudgetResponseDto updateBudget(
            Long id,
            BudgetRequestDto request
    );

    void deleteBudget(Long id);
}