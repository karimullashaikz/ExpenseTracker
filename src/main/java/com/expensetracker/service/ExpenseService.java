package com.expensetracker.service;






import com.expensetracker.model.Expense;
import com.expensetracker.model.OweDetail;
import com.expensetracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ExpenseService {
    
    @Autowired
    private ExpenseRepository expenseRepository;
    
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAllByOrderByDateDesc();
    }
    
    public Expense saveExpense(Expense expense) {
        return expenseRepository.save(expense);
    }
    
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }
    
    public List<OweDetail> calculateOwedAmounts() {
        List<Expense> expenses = getAllExpenses();
        Map<String, Map<String, Double>> oweMap = new HashMap<>();
        
        // Initialize all persons
        String[] persons = {"Karim", "Ram", "Bubbin"};
        for (String person : persons) {
            oweMap.put(person, new HashMap<>());
            for (String other : persons) {
                if (!person.equals(other)) {
                    oweMap.get(person).put(other, 0.0);
                }
            }
        }
        
        // Calculate owed amounts
        for (Expense expense : expenses) {
            String buyer = expense.getBuyer();
            List<String> participants = expense.getParticipants();
            double splitAmount = expense.getAmount() / participants.size();
            
            for (String participant : participants) {
                if (!participant.equals(buyer)) {
                    double currentAmount = oweMap.get(participant).get(buyer);
                    oweMap.get(participant).put(buyer, currentAmount + splitAmount);
                }
            }
        }
        
        // Simplify debts
        simplifyDebts(oweMap);
        
        // Convert to OweDetail list
        List<OweDetail> oweDetails = new ArrayList<>();
        for (String debtor : oweMap.keySet()) {
            for (String creditor : oweMap.get(debtor).keySet()) {
                double amount = oweMap.get(debtor).get(creditor);
                if (amount > 0) {
                    oweDetails.add(new OweDetail(debtor, creditor, amount));
                }
            }
        }
        
        return oweDetails;
    }
    
    private void simplifyDebts(Map<String, Map<String, Double>> oweMap) {
        // This is a simplified debt simplification algorithm
        // In a real application, you might want to implement a more robust algorithm
        
        String[] persons = oweMap.keySet().toArray(new String[0]);
        
        for (int i = 0; i < persons.length; i++) {
            for (int j = i + 1; j < persons.length; j++) {
                String personA = persons[i];
                String personB = persons[j];
                
                double aOwesB = oweMap.get(personA).get(personB);
                double bOwesA = oweMap.get(personB).get(personA);
                
                if (aOwesB > bOwesA) {
                    oweMap.get(personA).put(personB, aOwesB - bOwesA);
                    oweMap.get(personB).put(personA, 0.0);
                } else {
                    oweMap.get(personB).put(personA, bOwesA - aOwesB);
                    oweMap.get(personA).put(personB, 0.0);
                }
            }
        }
    }
}