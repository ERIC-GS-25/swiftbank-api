package com.banking.bankingapi;

import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class AccountRepository {
    private Map<String, Account> accounts = new HashMap<>();
    private int counter = 1;

    public Account createAccount(String ownerName) {
        String id = "ACC" + counter++;
        Account account = new Account(id, ownerName, 0.0);
        accounts.put(id, account);
        return account;
    }

    public Optional<Account> findById(String id) {
        return Optional.ofNullable(accounts.get(id));
    }

    public List<Account> findAll() {
        return new ArrayList<>(accounts.values());
    }
}