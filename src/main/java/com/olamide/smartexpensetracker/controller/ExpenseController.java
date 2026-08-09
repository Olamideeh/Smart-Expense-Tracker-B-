package com.olamide.smartexpensetracker.controller;
import com.olamide.smartexpensetracker.dto.CategorySummaryDto;
import com.olamide.smartexpensetracker.dto.ExpenseSummaryDto;
import org.springframework.data.domain.Page;
import com.olamide.smartexpensetracker.dto.ExpenseRequestDto;
import com.olamide.smartexpensetracker.dto.ExpenseResponseDto;
import com.olamide.smartexpensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
    public Page<ExpenseResponseDto> getAllExpenses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "expenseDate") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate,
            @RequestParam(required = false)BigDecimal minAmount,
            @RequestParam(required = false)BigDecimal maxAmount
            ) {
        return expenseService.getAllExpenses(
                page,
                size,
                sortBy,
                direction,
                category,
                startDate,
                endDate,
                minAmount,
                maxAmount

        );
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
    @GetMapping("/summary")
    public ExpenseSummaryDto getExpenseSummary() {
        return expenseService.getExpenseSummary();
    }
    @GetMapping("/summary/category")
    public List<CategorySummaryDto> getCategorySummary() {
        return expenseService.getCategorySummary();
    }
}