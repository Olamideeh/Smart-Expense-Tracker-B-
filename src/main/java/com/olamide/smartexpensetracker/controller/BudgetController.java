package com.olamide.smartexpensetracker.controller;

import com.olamide.smartexpensetracker.dto.BudgetRequestDto;
import com.olamide.smartexpensetracker.dto.BudgetResponseDto;
import com.olamide.smartexpensetracker.service.BudgetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgets")
@RequiredArgsConstructor
public class BudgetController {
    private final BudgetService budgetService;

    @PostMapping
    public BudgetResponseDto createBudget(
            @Valid @RequestBody BudgetRequestDto request
    ) {
        return budgetService.createBudget(request);
    }
    @GetMapping
    public List<BudgetResponseDto> getAllBudgets(){
        return budgetService.getAllBudgets();
    }
    @GetMapping("/{id}")
    public BudgetResponseDto getBudgetById(@PathVariable Long id){
        return budgetService.getBudgetById(id);
    }
    @PutMapping("/{id}")
    public BudgetResponseDto updateBudget(
            @PathVariable Long id,
            @Valid @RequestBody BudgetRequestDto request
    ){
        return budgetService.updateBudget(id, request);
    }
    @DeleteMapping("/{id}")
    public void deleteBudget(@PathVariable Long id){
        budgetService.deleteBudget(id);
    }
}
