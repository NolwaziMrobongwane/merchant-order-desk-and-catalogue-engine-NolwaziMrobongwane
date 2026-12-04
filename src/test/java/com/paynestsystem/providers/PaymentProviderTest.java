package com.paynestsystem.providers;

import com.paynestsystem.config.RoutingConfig;
import com.paynestsystem.domain.Transaction;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class PaymentProviderTest {

    private ProviderA providerA;
    private ProviderB providerB;

    @BeforeEach
    void setUp() {
        RoutingConfig config = new RoutingConfig();

        providerA = new ProviderA(
                config.getSupportedBanks().get("Provider A"));

        providerB = new ProviderB(
                config.getSupportedBanks().get("Provider B"));
    }

    private Transaction createTransaction(String bank) {
        return new Transaction(
                new BigDecimal("500.00"),
                bank,
                Instant.now());
    }

    @Test
    void shouldProcessPaymentThroughProviderA() {
        assertTrue(providerA.process(createTransaction("FNB")));
    }

    @Test
    void shouldProcessPaymentThroughProviderB() {
        assertTrue(providerB.process(createTransaction("ABSA")));
    }

    @Test
    void shouldRejectUnsupportedBank() {
        assertFalse(providerA.process(createTransaction("ABSA")));
        assertFalse(providerB.process(createTransaction("FNB")));
    }

    @Test
    void shouldRejectPaymentWhenProviderUnavailable() {
        providerA.setAvailable(false);

        assertFalse(providerA.isAvailable());
        assertFalse(providerA.process(createTransaction("Capitec")));
    }

    @Test
    void shouldRejectNullTransaction() {
        assertFalse(providerA.process(null));
    }

    @Test
    void shouldProcessPaymentWhenAvailabilityRestored() {
        providerA.setAvailable(false);
        providerA.setAvailable(true);

        assertTrue(providerA.process(createTransaction("Capitec")));
    }
}