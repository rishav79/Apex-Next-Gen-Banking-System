package com.bank.bankingsystem.service;

import com.bank.bankingsystem.model.Account;
import com.bank.bankingsystem.model.Transaction;
import com.bank.bankingsystem.repository.AccountRepository;
import com.bank.bankingsystem.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class Bank {

    @Autowired
    private AccountRepository repo;

    @Autowired
    private TransactionRepository txRepo;

    // CREATE ACCOUNT
    public String createAccount(long accNo, String name) {
        return createAccount(accNo, name, "SAVINGS");
    }

    // CREATE ACCOUNT WITH TIER
    public String createAccount(long accNo, String name, String accountType) {
        if (repo.existsById(accNo)) {
            return "Account already exists!";
        }

        Account acc = new Account(accNo, name, accountType);
        repo.save(acc);

        // Record creation transaction
        Transaction tx = new Transaction(
            accNo, 
            "WELCOME", 
            0.0, 
            "Welcome to the Digital Banking Platform! Account opened with " + acc.getAccountType() + " tier."
        );
        txRepo.save(tx);

        return "Account created successfully";
    }

    // DEPOSIT
    public String deposit(long accNo, double amount) {
        if (amount <= 0) {
            return "Amount must be greater than zero";
        }

        Account acc = repo.findById(accNo).orElse(null);
        if (acc == null) {
            return "Account not found";
        }

        if ("SUSPENDED".equalsIgnoreCase(acc.getStatus())) {
            return "Transaction rejected: Account is suspended";
        }

        acc.setBalance(acc.getBalance() + amount);
        repo.save(acc);

        // Record transaction
        Transaction tx = new Transaction(
            accNo,
            "DEPOSIT",
            amount,
            "Deposited cash through Online Portal"
        );
        txRepo.save(tx);

        return "Amount deposited successfully";
    }

    // WITHDRAW
    public String withdraw(long accNo, double amount) {
        if (amount <= 0) {
            return "Amount must be greater than zero";
        }

        Account acc = repo.findById(accNo).orElse(null);
        if (acc == null) {
            return "Account not found";
        }

        if ("SUSPENDED".equalsIgnoreCase(acc.getStatus())) {
            return "Transaction rejected: Account is suspended";
        }

        if (acc.getBalance() < amount) {
            return "Insufficient balance";
        }

        acc.setBalance(acc.getBalance() - amount);
        repo.save(acc);

        // Record transaction
        Transaction tx = new Transaction(
            accNo,
            "WITHDRAWAL",
            amount,
            "Withdrawn cash through Online Portal"
        );
        txRepo.save(tx);

        return "Amount withdrawn successfully";
    }

    // CHECK BALANCE
    public double getBalance(long accNo) {
        Account acc = repo.findById(accNo).orElse(null);
        if (acc == null) {
            throw new RuntimeException("Account not found");
        }
        return acc.getBalance();
    }

    // GET ACCOUNT
    public Account getAccount(long accNo) {
        return repo.findById(accNo).orElse(null);
    }

    // TOGGLE ACCOUNT STATUS
    public String toggleStatus(long accNo) {
        Account acc = repo.findById(accNo).orElse(null);
        if (acc == null) {
            return "Account not found";
        }

        String newStatus = "ACTIVE".equalsIgnoreCase(acc.getStatus()) ? "SUSPENDED" : "ACTIVE";
        acc.setStatus(newStatus);
        repo.save(acc);

        Transaction tx = new Transaction(
            accNo,
            "STATUS_CHANGE",
            0.0,
            "Account status set to " + newStatus
        );
        txRepo.save(tx);

        return "Account is now " + newStatus;
    }

    // TRANSFER
    @Transactional
    public String transfer(long from, long to, double amount) {
        if (amount <= 0) {
            return "Amount must be greater than zero";
        }
        if (from == to) {
            return "Cannot transfer to the same account";
        }

        Account sender = repo.findById(from).orElse(null);
        Account receiver = repo.findById(to).orElse(null);

        if (sender == null || receiver == null) {
            return "Invalid account";
        }

        if ("SUSPENDED".equalsIgnoreCase(sender.getStatus())) {
            return "Transaction rejected: Sender account is suspended";
        }

        if ("SUSPENDED".equalsIgnoreCase(receiver.getStatus())) {
            return "Transaction rejected: Receiver account is suspended";
        }

        if (sender.getBalance() < amount) {
            return "Insufficient funds";
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        repo.save(sender);
        repo.save(receiver);

        // Record sender's transaction
        Transaction txSender = new Transaction(
            from,
            "TRANSFER_SENT",
            amount,
            "Transferred funds to Account #" + to
        );
        txRepo.save(txSender);

        // Record receiver's transaction
        Transaction txReceiver = new Transaction(
            to,
            "TRANSFER_RECEIVED",
            amount,
            "Received funds from Account #" + from
        );
        txRepo.save(txReceiver);

        return "Transfer successful";
    }

    // TRANSACTIONS
    public List<Transaction> getTransactions(long accNo) {
        Account acc = repo.findById(accNo).orElse(null);
        if (acc == null) {
            throw new RuntimeException("Account not found");
        }
        return txRepo.findByAccNoOrderByTimestampDesc(accNo);
    }
}