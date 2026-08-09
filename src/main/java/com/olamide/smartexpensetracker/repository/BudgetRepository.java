package com.olamide.smartexpensetracker.repository;

import com.olamide.smartexpensetracker.entity.Budget;
import com.olamide.smartexpensetracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BudgetRepository extends JpaRepository<Budget,Long> {
    List<Budget> findByUser(User user);
    Optional<Budget> findByIdAndUser(Long id, User user);
    List<Budget> findByUserAndCategoryIgnoreCase(User user, String category);
    List<Budget> findByUserAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            User user,
            LocalDate date,
            LocalDate sameDate
    );
}
