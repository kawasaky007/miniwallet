package com.miniwallet.ledger;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryAccountRepository  implements  AccountRepository{

    private final Map<String, Account> accounts = new HashMap<>();
    @Override
    public void save(Account account) {
        accounts.put(account.id(),account);
    }

    @Override
    public Optional<Account> findById(String id) {
        Account found = accounts.get(id);
        return Optional.ofNullable(found);
    }

    @Override
    public List<Account> findAll() {
        return List.copyOf(accounts.values());
    }
}
