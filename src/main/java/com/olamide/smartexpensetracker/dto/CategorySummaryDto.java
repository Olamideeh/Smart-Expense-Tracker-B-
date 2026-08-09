package com.olamide.smartexpensetracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class CategorySummaryDto {
    private String category;
    private BigDecimal totalAmount;
}
