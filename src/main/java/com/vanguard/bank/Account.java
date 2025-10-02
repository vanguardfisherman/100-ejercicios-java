package com.vanguard.bank;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Objects;

public class Account {
    private final int id;
    private final String owner;
    private final AccountType type;
    private BigDecimal balance;
    private final LocalDateTime createdAt;

    public Account(int id, String owner, AccountType type) {
        if (owner == null || owner.trim().isEmpty())
            throw new IllegalArgumentException("El titular no puede estar vacío.");
        if (type == null) throw new IllegalArgumentException("Tipo de cuenta requerido.");
        this.id = id;
        this.owner = owner.trim();
        this.type = type;
        this.balance = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
        this.createdAt = LocalDateTime.now();
    }

    // --- Operaciones internas (validan y ajustan escala) ---
    public void deposit(BigDecimal amount) {
        BigDecimal a = norm(amount);
        if (a.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Depósito debe ser > 0.");
        balance = balance.add(a);
    }

    public void withdraw(BigDecimal amount) {
        BigDecimal a = norm(amount);
        if (a.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Giro debe ser > 0.");
        if (a.compareTo(balance) > 0)
            throw new IllegalArgumentException("Fondos insuficientes.");
        balance = balance.subtract(a);
    }

    private BigDecimal norm(BigDecimal x) {
        if (x == null) throw new IllegalArgumentException("Monto requerido.");
        return x.setScale(2, RoundingMode.HALF_EVEN);
    }

    // --- Getters ---
    public int getId() { return id; }
    public String getOwner() { return owner; }
    public AccountType getType() { return type; }
    public BigDecimal getBalance() { return balance; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override public String toString() {
        return String.format("#%d | %-10s | %-8s | %s",
                id, owner, type, "$" + balance.toPlainString());
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Account)) return false;
        Account a = (Account) o;
        return id == a.id;
    }

    @Override public int hashCode() { return Objects.hash(id); }
}
