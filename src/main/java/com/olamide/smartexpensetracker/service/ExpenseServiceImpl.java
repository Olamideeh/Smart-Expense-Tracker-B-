package com.olamide.smartexpensetracker.service;
import com.olamide.smartexpensetracker.entity.Expense;
import com.olamide.smartexpensetracker.entity.User;
import com.olamide.smartexpensetracker.mapper.ExpenseMapper;
import com.olamide.smartexpensetracker.specification.ExpenseSpecification;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.olamide.smartexpensetracker.exception.ExpenseNotFoundException;
import com.olamide.smartexpensetracker.exception.UnauthorizedExpenseAccessException;
import com.olamide.smartexpensetracker.repository.UserRepository;
import com.olamide.smartexpensetracker.dto.ExpenseRequestDto;
import com.olamide.smartexpensetracker.dto.ExpenseResponseDto;
import com.olamide.smartexpensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.olamide.smartexpensetracker.dto.ExpenseSummaryDto;
import com.olamide.smartexpensetracker.dto.CategorySummaryDto;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final ExpenseMapper expenseMapper  ;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository,UserRepository userRepository,ExpenseMapper expenseMapper) {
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
    public Page<ExpenseResponseDto> getAllExpenses(
            int page,
            int size,
            String sortBy,
            String direction,
            String category,
            LocalDate startDate,
            LocalDate endDate,
            BigDecimal minAmount,
            BigDecimal maxAmount) {

        User currentUser = getCurrentUser();

        Sort.Direction sortDirection =
                Sort.Direction.fromString(direction);

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );

        Specification<Expense> specification =
                ExpenseSpecification.hasUser(currentUser);

        if (category != null && !category.isBlank()) {
            specification = specification.and(
                    ExpenseSpecification.hasCategory(category)
            );
        }

        if (startDate != null && endDate != null) {
            specification = specification.and(
                    ExpenseSpecification.expenseDateBetween(
                            startDate,
                            endDate
                    )
            );
        }

        if (minAmount != null && maxAmount != null) {
            specification = specification.and(
                    ExpenseSpecification.amountBetween(
                            minAmount,
                            maxAmount
                    )
            );
        }

        return expenseRepository
                .findAll(specification, pageable)
                .map(expenseMapper::toResponseDto);
    }

    @Override
    public ExpenseResponseDto getExpenseById(Long id) {
        User currentUser = getCurrentUser();
        Expense expense =expenseRepository.findById(id)
                .orElseThrow(()-> new ExpenseNotFoundException("Expense not found!"));
        if (!expense.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedExpenseAccessException("you are not authorized to view this expense!");
        }
        return expenseMapper.toResponseDto(expense);
    }

    @Override
    public ExpenseResponseDto updateExpense(Long id, ExpenseRequestDto request) {
        User currentUser = getCurrentUser();
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(()-> new ExpenseNotFoundException("Expense not found!"));
        if (!expense.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedExpenseAccessException("you are not authorized to view this expense!");
        }

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setDescription(request.getDescription());
        expense.setExpenseDate(request.getExpenseDate());

        Expense updatedExpense = expenseRepository.save(expense);
        return expenseMapper.toResponseDto(updatedExpense);
    }

    @Override
    public void deleteExpense(Long id) {
        User currentUser = getCurrentUser();
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(()-> new ExpenseNotFoundException("Expense not found!"));

        if (!expense.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedExpenseAccessException("you are not authorized to view this expense!");

        }
        expenseRepository.delete(expense);
    }
    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email =authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public ExpenseSummaryDto getExpenseSummary() {

        User currentUser = getCurrentUser();

        long totalExpenses =
                expenseRepository.countExpensesByUser(currentUser);

        BigDecimal totalAmount =
                expenseRepository.sumAmountByUser(currentUser);

        BigDecimal averageExpense =
                expenseRepository.averageAmountByUser(currentUser);

        return new ExpenseSummaryDto(
                totalExpenses,
                totalAmount,
                averageExpense
        );
    }
    @Override
    public List<CategorySummaryDto> getCategorySummary() {

        User currentUser = getCurrentUser();

        return expenseRepository.getCategorySummary(currentUser);
    }
}