package com.paynestsystem.domain;

import java.time.Instant;
import java.math.BigDecimal;

/**
 * Represents a payment transaction for routing and risk evaluation (Capstone 3).
 */
public class Transaction {

    private final BigDecimal amount;
    private final String bank;
    private final Instant timestamp;

    public Transaction(BigDecimal amount, String bank, Instant timestamp) {
        // insert validation rules
        if (amount == null || amount.signum() <= 0){
            throw new IllegalArgumentException("Amount cannot be greater than zero");
        }
        if  (bank == null || bank.isBlank()){
            throw new IllegalArgumentException("Bank must not be empty.");
        }
        if (timestamp == null){
            throw new IllegalArgumentException("Timestamp cannot be null.");
        }

        this.amount = amount;
        this.bank = bank;
        this.timestamp = timestamp;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getBank() {
        return bank;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
