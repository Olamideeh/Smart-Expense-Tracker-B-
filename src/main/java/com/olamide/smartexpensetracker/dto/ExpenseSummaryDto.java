package com.olamide.smartexpensetracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class ExpenseSummaryDto {
    private long totalExpense;
    private BigDecimal totalAmount;
    private BigDecimal averageExpense;
}
