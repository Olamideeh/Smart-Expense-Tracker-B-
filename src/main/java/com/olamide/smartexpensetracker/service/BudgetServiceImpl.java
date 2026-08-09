package com.olamide.smartexpensetracker.service;

import com.olamide.smartexpensetracker.dto.BudgetRequestDto;
import com.olamide.smartexpensetracker.dto.BudgetResponseDto;
import com.olamide.smartexpensetracker.entity.Budget;
import com.olamide.smartexpensetracker.entity.User;
import com.olamide.smartexpensetracker.exception.UnauthorizedExpenseAccessException;
import com.olamide.smartexpensetracker.mapper.BudgetMapper;
import com.olamide.smartexpensetracker.repository.BudgetRepository;
import com.olamide.smartexpensetracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BudgetServiceImpl implements BudgetService {

    private final BudgetRepository budgetRepository;
    private final UserRepository userRepository;
    private final BudgetMapper budgetMapper;

    @Override
    public BudgetResponseDto createBudget(BudgetRequestDto request) {

        User currentUser = getCurrentUser();

        Budget budget = budgetMapper.toEntity(request);

        budget.setUser(currentUser);

        Budget savedBudget = budgetRepository.save(budget);

        return budgetMapper.toResponseDto(savedBudget);
    }

    @Override
    public List<BudgetResponseDto> getAllBudgets() {

        User currentUser = getCurrentUser();

        return budgetRepository.findByUser(currentUser)
                .stream()
                .map(budgetMapper::toResponseDto)
                .toList();
    }

    @Override
    public BudgetResponseDto getBudgetById(Long id) {

        User currentUser = getCurrentUser();

        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Budget not found"));

        checkOwnership(budget, currentUser);

        return budgetMapper.toResponseDto(budget);
    }

    @Override
    public BudgetResponseDto updateBudget(
            Long id,
            BudgetRequestDto request) {

        User currentUser = getCurrentUser();

        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Budget not found"));

        checkOwnership(budget, currentUser);

        budget.setCategory(request.getCategory());
        budget.setAmount(request.getAmount());
        budget.setStartDate(request.getStartDate());
        budget.setEndDate(request.getEndDate());

        Budget updatedBudget = budgetRepository.save(budget);

        return budgetMapper.toResponseDto(updatedBudget);
    }

    @Override
    public void deleteBudget(Long id) {

        User currentUser = getCurrentUser();

        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Budget not found"));

        checkOwnership(budget, currentUser);

        budgetRepository.delete(budget);
    }

    private User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    private void checkOwnership(
            Budget budget,
            User currentUser) {

        if (!budget.getUser()
                .getId()
                .equals(currentUser.getId())) {

            throw new UnauthorizedExpenseAccessException(
                    "You are not authorized to access this budget!");
        }
    }
}