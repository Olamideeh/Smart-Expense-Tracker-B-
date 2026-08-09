package com.olamide.smartexpensetracker.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BudgetRequestDto {
    @NotBlank(message ="category is required")
    @Size(max= 50,message = "category must not exceed 50 character")
    private String category;
    @NotNull(message = "budget amount is required")
    @DecimalMin(value = "0.01",message = "budget amount must be greater than 0")
    private BigDecimal amount;
    @NotNull(message = "Start date is required")
    private LocalDate startDate;
    @NotNull(message = "End date is required")
    private LocalDate endDate;
}
