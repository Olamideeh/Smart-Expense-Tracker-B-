package com.olamide.smartexpensetracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BudgetResponseDto {
    private Long id;
    private String category;
    private BigDecimal amount;
    private LocalDate startDate;
    private LocalDate endDate;
}
