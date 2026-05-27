package com.bank.bankingsystem.controller;

import com.bank.bankingsystem.model.Account;
import com.bank.bankingsystem.model.Transaction;
import com.bank.bankingsystem.service.Bank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/bank")
public class BankController {

    @Autowired
    private Bank bank;

    @PostMapping("/create/{accNo}/{name}")
    public String createAccount(
            @PathVariable long accNo, 
            @PathVariable String name,
            @RequestParam(required = false, defaultValue = "SAVINGS") String type) {
        return bank.createAccount(accNo, name, type);
    }

    @PostMapping("/deposit/{accNo}/{amt}")
    public String deposit(@PathVariable long accNo, @PathVariable double amt) {
        return bank.deposit(accNo, amt);
    }

    @PostMapping("/withdraw/{accNo}/{amt}")
    public String withdraw(@PathVariable long accNo, @PathVariable double amt) {
        return bank.withdraw(accNo, amt);
    }

    @GetMapping("/balance/{accNo}")
    public double balance(@PathVariable long accNo) {
        return bank.getBalance(accNo);
    }

    @PostMapping("/transfer/{from}/{to}/{amt}")
    public String transfer(@PathVariable long from, @PathVariable long to, @PathVariable double amt) {
        return bank.transfer(from, to, amt);
    }

    @GetMapping("/transactions/{accNo}")
    public List<Transaction> transactions(@PathVariable long accNo) {
        return bank.getTransactions(accNo);
    }

    @GetMapping("/account/{accNo}")
    public Account getAccount(@PathVariable long accNo) {
        return bank.getAccount(accNo);
    }

    @PostMapping("/toggle-status/{accNo}")
    public String toggleStatus(@PathVariable long accNo) {
        return bank.toggleStatus(accNo);
    }
}