package com.mybank.service;

import com.mybank.model.Transaction;
import com.mybank.model.User;
import com.mybank.repository.TransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserService userService;

    public TransactionService(TransactionRepository transactionRepository, UserService userService) {
        this.transactionRepository = transactionRepository;
        this.userService = userService;
    }

    // DEPOSIT
    public void deposit(User user, double amount) {
        user.setBalance(user.getBalance() + amount);

        Transaction tx = new Transaction();
        tx.setType("Deposit");
        tx.setAmount(amount);
        tx.setUserId(user.getId());

        transactionRepository.save(tx);
        userService.update(user);
    }

    // WITHDRAW
    public boolean withdraw(User user, double amount) {
        if (user.getBalance() < amount) {
            return false; // insufficient balance
        }

        user.setBalance(user.getBalance() - amount);

        Transaction tx = new Transaction();
        tx.setType("Withdraw");
        tx.setAmount(amount);
        tx.setUserId(user.getId());

        transactionRepository.save(tx);
        userService.update(user);

        return true;
    }

    // GET TRANSACTIONS BY USER
    public java.util.List<Transaction> getTransactionsByUser(Long userId) {
        return transactionRepository.findByUserId(userId);
    }
}
