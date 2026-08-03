package com.olamide.smartexpensetracker.service;
import com.olamide.smartexpensetracker.entity.Expense;
import com.olamide.smartexpensetracker.repository.UserRepository;
import com.olamide.smartexpensetracker.dto.ExpenseRequestDto;
import com.olamide.smartexpensetracker.dto.ExpenseResponseDto;
import com.olamide.smartexpensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;
import com.olamide.smartexpensetracker.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.olamide.smartexpensetracker.mapper.ExpenseMapper;

import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private ExpenseMapper expenseMapper;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository,UserRepository userRepository) {
        this.expenseRepository = expenseRepository;
        this .userRepository = userRepository;
        this .expenseMapper = expenseMapper;
    }

    private ExpenseResponseDto mapToResponseDto(Expense expense) {

        ExpenseResponseDto response = new ExpenseResponseDto();

        response.setId(expense.getId());
        response.setTitle(expense.getTitle());
        response.setAmount(expense.getAmount());
        response.setCategory(expense.getCategory());
        response.setDescription(expense.getDescription());
        response.setExpenseDate(expense.getExpenseDate());

        return response;
    }

    @Override
    public ExpenseResponseDto createExpense(ExpenseRequestDto request) {
        User currentUser = getCurrentUser();
        Expense expense = expenseMapper.toEntity(request);
        expense.setUser(currentUser);
        Expense savedExpense = expenseRepository.save(expense);
        return expenseMapper.toResponseDto(savedExpense);
    }

    @Override
    public List<ExpenseResponseDto> getAllExpenses() {
        User currentUser = getCurrentUser();
        return expenseRepository.findByUser(currentUser)
                .stream()
                .map(expenseMapper::toResponseDto)
                .toList();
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
    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email =authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}