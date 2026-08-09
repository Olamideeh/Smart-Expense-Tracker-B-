package com.olamide.smartexpensetracker.mapper;

import com.olamide.smartexpensetracker.dto.BudgetRequestDto;
import com.olamide.smartexpensetracker.dto.BudgetResponseDto;
import com.olamide.smartexpensetracker.entity.Budget;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BudgetMapper {
    Budget toEntity(BudgetRequestDto requestDto);
    BudgetResponseDto toResponseDto (Budget budget);
}
