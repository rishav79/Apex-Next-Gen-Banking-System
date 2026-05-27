package com.bank.bankingsystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Account {

    @Id
    private Long accNo;

    private String name;
    private double balance;
    private String accountType; // SAVINGS, CHECKING, PREMIUM
    private LocalDateTime createdAt;
    private String status; // ACTIVE, SUSPENDED

    // ✅ REQUIRED by Hibernate
    public Account() {
    }

    // Constructor
    public Account(long accNo, String name) {
        this.accNo = accNo;
        this.name = name;
        this.balance = 0.0;
        this.accountType = "SAVINGS";
        this.createdAt = LocalDateTime.now();
        this.status = "ACTIVE";
    }

    // Advanced Constructor
    public Account(long accNo, String name, String accountType) {
        this.accNo = accNo;
        this.name = name;
        this.balance = 0.0;
        this.accountType = accountType != null ? accountType.toUpperCase() : "SAVINGS";
        this.createdAt = LocalDateTime.now();
        this.status = "ACTIVE";
    }

    // GETTERS & SETTERS
    public long getAccNo() {
        return accNo;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType != null ? accountType : "SAVINGS";
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt != null ? createdAt : LocalDateTime.now();
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getStatus() {
        return status != null ? status : "ACTIVE";
    }

    public void setStatus(String status) {
        this.status = status;
    }
}