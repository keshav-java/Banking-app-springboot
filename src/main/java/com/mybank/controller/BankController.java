package com.mybank.controller;

import com.mybank.model.User;
import com.mybank.service.TransactionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BankController {

    private final TransactionService transactionService;

    public BankController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // SHOW DEPOSIT PAGE (GET)
    @GetMapping("/deposit")
    public String depositPage(HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/";
        }
        return "deposit";
    }

    // HANDLE DEPOSIT (POST)
    @PostMapping("/deposit")
    public String deposit(@RequestParam double amount, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/";
        }

        transactionService.deposit(user, amount);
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

    // HANDLE WITHDRAW (POST)
    @PostMapping("/withdraw")
    public String withdraw(@RequestParam double amount, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/";
        }

        boolean success = transactionService.withdraw(user, amount);

        if (!success) {
            model.addAttribute("error", "Insufficient balance!");
            return "withdraw";
        }

        return "redirect:/dashboard?type=withdraw";
    }
}