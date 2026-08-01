package com.olamide.smartexpensetracker.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class ExpenseResponseDto {

    private Long id;

    private String title;

    private BigDecimal amount;

    private String category;

    private String description;

    private LocalDate expenseDate;
}