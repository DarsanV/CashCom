package com.example.CashCom.ExpenseTrack;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepo repo;

    private double balance = 0;

    public double setBalance(double amount) {
        this.balance = amount;
        return balance;
    }

    public double getBalance() {
        return balance;
    }

    public Expense addExpense(Expense e) {

        e.setTimestamp(LocalDateTime.now());

        if (e.getType().equalsIgnoreCase("income")) {
            balance += e.getAmount();
        } else {
            balance -= e.getAmount();
        }

        return repo.save(e);
    }

    public List<Expense> getAll() {
        return repo.findAll();
    }

    public void deleteExpense(String id) {

        repo.findById(id).ifPresent(e -> {
            if (e.getType().equalsIgnoreCase("income"))
                balance -= e.getAmount();
            else
                balance += e.getAmount();
        });

        repo.deleteById(id);
    }

    public Expense updateExpense(String id, Expense updated) {

        return repo.findById(id).map(old -> {

            // undo old value effect
            if (old.getType().equalsIgnoreCase("income"))
                balance -= old.getAmount();
            else
                balance += old.getAmount();

            old.setType(updated.getType());
            old.setAmount(updated.getAmount());
            old.setDescription(updated.getDescription());
            old.setTags(updated.getTags());
            old.setTimestamp(LocalDateTime.now());

            // apply new effect
            if (updated.getType().equalsIgnoreCase("income"))
                balance += updated.getAmount();
            else
                balance -= updated.getAmount();

            return repo.save(old);

        }).orElse(null);
    }
}

