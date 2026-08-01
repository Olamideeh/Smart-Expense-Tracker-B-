package com.olamide.smartexpensetracker.repository;

import com.olamide.smartexpensetracker.entity.Expense;
import com.olamide.smartexpensetracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUser(User user);

}