package com.olamide.smartexpensetracker.repository;

import com.olamide.smartexpensetracker.entity.Expense;
import com.olamide.smartexpensetracker.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface ExpenseRepository extends JpaRepository<Expense, Long> ,
        JpaSpecificationExecutor<Expense> {

}