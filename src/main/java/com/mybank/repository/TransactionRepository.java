package com.mybank.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mybank.model.Transaction;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUserId(Long userId);
}