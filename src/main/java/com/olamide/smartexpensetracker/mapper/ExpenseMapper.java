package com.olamide.smartexpensetracker.mapper;

import com.olamide.smartexpensetracker.dto.ExpenseRequestDto;
import com.olamide.smartexpensetracker.dto.ExpenseResponseDto;
import com.olamide.smartexpensetracker.entity.Expense;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface ExpenseMapper {
    Expense toEntity(ExpenseRequestDto requestDto);
    ExpenseResponseDto toResponseDto(Expense expense);
}
