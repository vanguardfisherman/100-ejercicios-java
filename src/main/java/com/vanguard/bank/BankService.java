package com.vanguard.bank;

import java.math.BigDecimal;
import java.util.*;

public class BankService {
    private final Map<Integer, Account> accounts = new LinkedHashMap<>();
    private int nextId = 1001; // numeración bonita

    // CREATE
    public Account create(String owner, AccountType type) {
        Account acc = new Account(nextId++, owner, type);
        accounts.put(acc.getId(), acc);
        return acc;
    }

    // READ
    public List<Account> listAll() {
        return new ArrayList<>(accounts.values());
    }

    public Optional<Account> findById(int id) {
        return Optional.ofNullable(accounts.get(id));
    }

    public List<Account> searchByOwner(String q) {
        String s = (q == null ? "" : q.trim().toLowerCase(Locale.ROOT));
        List<Account> out = new ArrayList<>();
        for (Account a : accounts.values()) {
            if (a.getOwner().toLowerCase(Locale.ROOT).contains(s)) out.add(a);
        }
        return out;
    }

    // UPDATE-like (operaciones)
    public void deposit(int id, BigDecimal amount) {
        Account a = accounts.get(id);
        if (a == null) throw new IllegalArgumentException("Cuenta no existe: " + id);
        a.deposit(amount);
    }

    public void withdraw(int id, BigDecimal amount) {
        Account a = accounts.get(id);
        if (a == null) throw new IllegalArgumentException("Cuenta no existe: " + id);
        a.withdraw(amount);
    }

    public void transfer(int fromId, int toId, BigDecimal amount) {
        if (fromId == toId) throw new IllegalArgumentException("No puedes transferir a la misma cuenta.");
        Account from = accounts.get(fromId);
        Account to   = accounts.get(toId);
        if (from == null || to == null) throw new IllegalArgumentException("Cuenta origen/destino no existe.");
        // orden consistente: retirar primero, luego depositar
        from.withdraw(amount);
        to.deposit(amount);
    }

    // DELETE (opcional: solo si el saldo es 0)
    public boolean deleteIfZero(int id) {
        Account a = accounts.get(id);
        if (a == null) return false;
        if (a.getBalance().signum() != 0)
            throw new IllegalStateException("No se puede eliminar: saldo distinto de 0.");
        accounts.remove(id);
        return true;
    }
}
