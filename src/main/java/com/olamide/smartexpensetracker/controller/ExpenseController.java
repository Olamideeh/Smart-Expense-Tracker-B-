package com.olamide.smartexpensetracker.controller;

import com.olamide.smartexpensetracker.dto.ExpenseRequestDto;
import com.olamide.smartexpensetracker.dto.ExpenseResponseDto;
import com.olamide.smartexpensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ExpenseResponseDto createExpense(
            @Valid @RequestBody ExpenseRequestDto request
    ) {
        return expenseService.createExpense(request);
    }

    @GetMapping
    public List<ExpenseResponseDto> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    @GetMapping("/{id}")
    public ExpenseResponseDto getExpenseById(
            @PathVariable Long id
    ) {
        return expenseService.getExpenseById(id);
    }

    @PutMapping("/{id}")
    public ExpenseResponseDto updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRequestDto request
    ) {
        return expenseService.updateExpense(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteExpense(
            @PathVariable Long id
    ) {
        expenseService.deleteExpense(id);
    }

    @GetMapping("/test")
    public String test() {
        return "JWT Authentication is working!";
    }
}