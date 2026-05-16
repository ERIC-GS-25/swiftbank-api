package com.banking.bankingapi;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountRepository repo;

    public AccountController(AccountRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Account createAccount(@RequestParam String name) {
        return repo.createAccount(name);
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable String id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
    }
@PostMapping("/{id}/deposit")
public Account deposit(@PathVariable String id, @RequestParam double amount) {
    Account account = repo.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
    account.setBalance(account.getBalance() + amount);
    return account;
}

@PostMapping("/{id}/withdraw")
public Account withdraw(@PathVariable String id, @RequestParam double amount) {
    Account account = repo.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
    if (amount > account.getBalance()) {
        throw new RuntimeException("Insufficient balance");
    }
    account.setBalance(account.getBalance() - amount);
    return account;
}

@GetMapping("/{id}/balance")
public double getBalance(@PathVariable String id) {
    return repo.findById(id).orElseThrow(() -> new RuntimeException("Account not found")).getBalance();
}}