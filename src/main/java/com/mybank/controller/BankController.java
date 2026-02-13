package com.mybank.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.mybank.model.*;
import com.mybank.repository.TransactionRepository;
import com.mybank.service.UserService;

@Controller
public class BankController {

    private final UserService userService;
    private final TransactionRepository txRepo;

    public BankController(UserService userService, TransactionRepository txRepo) {
        this.userService = userService;
        this.txRepo = txRepo;
    }

    // SHOW DEPOSIT PAGE (GET)
    @GetMapping("/deposit")
    public String depositPage(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/";
        }
        return "deposit";
    }

    //  HANDLE DEPOSIT (POST)
    @PostMapping("/deposit")
    public String deposit(@RequestParam double amount, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/";
        }

        user.setBalance(user.getBalance() + amount);

        Transaction tx = new Transaction();
        tx.setType("Deposit");
        tx.setAmount(amount);
        tx.setUserId(user.getId());

        txRepo.save(tx);
        userService.update(user);

        return "redirect:/dashboard?type=deposit";
    }

    // SHOW WITHDRAW PAGE (GET)
    @GetMapping("/withdraw")
    public String withdrawPage(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/";
        }
        return "withdraw";
    }

    //  HANDLE WITHDRAW (POST)
    @PostMapping("/withdraw")
    public String withdraw(@RequestParam double amount, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/";
        }

        user.setBalance(user.getBalance() - amount);

        Transaction tx = new Transaction();
        tx.setType("Withdraw");
        tx.setAmount(amount);
        tx.setUserId(user.getId());

        txRepo.save(tx);
        userService.update(user);

        return "redirect:/dashboard?type=withdraw";
    }
}