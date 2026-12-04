package com.paynestsystem.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    private final Instant timestamp = Instant.now();

    @Test
    void shouldCreateValidTransaction() {

        BigDecimal amount = new BigDecimal("500.00");

        Transaction transaction = new Transaction(
                amount, "Capitec", timestamp);

        assertEquals(amount, transaction.getAmount());
        assertEquals("Capitec", transaction.getBank());
        assertEquals(timestamp, transaction.getTimestamp());
    }

    @Test
    void shouldRejectNullAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(null, "Capitec", timestamp));
    }

    @Test
    void shouldRejectZeroAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(
                        BigDecimal.ZERO, "Capitec", timestamp));
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(
                        new BigDecimal("-500.00"), "Capitec", timestamp));
    }

    @Test
    void shouldRejectNullBank() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(
                        new BigDecimal("500.00"), null, timestamp));
    }

    @Test
    void shouldRejectBlankBank() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(
                        new BigDecimal("500.00"), " ", timestamp));
    }

    @Test
    void shouldRejectNullTimestamp() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction(
                        new BigDecimal("500.00"), "Capitec", null));
    }
}