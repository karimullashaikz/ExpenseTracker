package com.expensetracker.repository;
import com.expensetracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findAllByOrderByDateDesc();
    
    @Query("SELECT e FROM Expense e WHERE e.buyer = ?1 OR ?1 MEMBER OF e.participants")
    List<Expense> findByPersonInvolved(String personName);
}