package com.olamide.smartexpensetracker.mapper;

import com.olamide.smartexpensetracker.dto.ExpenseRequestDto;
import com.olamide.smartexpensetracker.dto.ExpenseResponseDto;
import com.olamide.smartexpensetracker.entity.Expense;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {
    Expense toEntity(ExpenseRequestDto requestDto);
    ExpenseResponseDto toResponseDto(Expense expense);
}
