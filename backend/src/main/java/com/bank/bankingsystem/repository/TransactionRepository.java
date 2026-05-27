package com.bank.bankingsystem.repository;

import com.bank.bankingsystem.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByAccNoOrderByTimestampDesc(long accNo);
}
