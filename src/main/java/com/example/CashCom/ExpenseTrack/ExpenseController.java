package com.example.CashCom.ExpenseTrack;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expense")
@CrossOrigin("*")
public class ExpenseController {

    @Autowired
    private ExpenseService service;

    @PostMapping("/set-balance")
    public double setBalance(@RequestParam double amount) {
        return service.setBalance(amount);
    }

    @GetMapping("/balance")
    public double getBalance() {
        return service.getBalance();
    }

    @PostMapping
    public Expense create(@RequestBody Expense expense) {
        return service.addExpense(expense);
    }

    @GetMapping
    public List<Expense> getAll() {
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.deleteExpense(id);
        return "Deleted";
    }

    @PutMapping("/{id}")
    public Expense update(@PathVariable String id, @RequestBody Expense expense) {
        return service.updateExpense(id, expense);
    }
}
