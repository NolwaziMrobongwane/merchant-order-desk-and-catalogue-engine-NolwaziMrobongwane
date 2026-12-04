package com.paynestsystem.routing;

import com.paynestsystem.config.RoutingConfig;
import com.paynestsystem.domain.Transaction;
import com.paynestsystem.providers.ProviderA;
import com.paynestsystem.providers.ProviderB;
import com.paynestsystem.rules.AmountRoutingRule;
import com.paynestsystem.rules.BankSupportRule;
import com.paynestsystem.rules.FallbackRule;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DefaultRoutingEngineTest {

    private ProviderA providerA;
    private ProviderB providerB;
    private RoutingEngine engine;

    @BeforeEach
    void setUp() {

        RoutingConfig config = new RoutingConfig();

        providerA = new ProviderA(
                config.getSupportedBanks().get("Provider A"));

        providerB = new ProviderB(
                config.getSupportedBanks().get("Provider B"));

        engine = new DefaultRoutingEngine(
                List.of(
                        new BankSupportRule(10, config),
                        new AmountRoutingRule(20, config),
                        new FallbackRule(30, config)
                ),
                List.of(providerA, providerB),
                config
        );
    }

    @Test
    void shouldRouteLowAmountToProviderA() {

        Transaction transaction = new Transaction(
                new BigDecimal("500.00"),
                "Capitec",
                Instant.now());

        RouteDecision decision = engine.route(transaction);

        assertEquals(providerA, decision.getSelectedProvider());
        assertFalse(decision.isFallbackUsed());
    }

    @Test
    void shouldRejectUnsupportedBank() {

        Transaction transaction = new Transaction(
                new BigDecimal("500.00"),
                "Unknown Bank",
                Instant.now());

        RouteDecision decision = engine.route(transaction);

        assertNull(decision.getSelectedProvider());
        assertFalse(decision.isFallbackUsed());
        assertTrue(decision.getReason().contains("Unsupported bank"));
    }

    @Test
    void shouldUseFallbackWhenProviderAIsUnavailable() {

        providerA.setAvailable(false);

        Transaction transaction = new Transaction(
                new BigDecimal("500.00"),
                "Capitec",
                Instant.now());

        RouteDecision decision = engine.route(transaction);

        assertEquals(providerB, decision.getSelectedProvider());
        assertTrue(decision.isFallbackUsed());
        assertTrue(decision.getAppliedRules().contains("FallbackRule"));
    }

    @Test
    void shouldRouteHighAmountToProviderB() {

        Transaction transaction = new Transaction(
                new BigDecimal("2500.00"),
                "Capitec",
                Instant.now());

        RouteDecision decision = engine.route(transaction);

        assertEquals(providerB, decision.getSelectedProvider());
        assertFalse(decision.isFallbackUsed());
    }

    @Test
    void shouldRouteExactThresholdToProviderA() {

        Transaction transaction = new Transaction(
                new BigDecimal("1000.00"),
                "Capitec",
                Instant.now());

        RouteDecision decision = engine.route(transaction);

        assertEquals(providerA, decision.getSelectedProvider());
        assertFalse(decision.isFallbackUsed());
    }

    @Test
    void shouldUseFallbackWhenPreferredProviderDoesNotSupportBank() {

        Transaction transaction = new Transaction(
                new BigDecimal("500.00"),
                "ABSA",
                Instant.now());

        RouteDecision decision = engine.route(transaction);

        assertEquals(providerB, decision.getSelectedProvider());
        assertTrue(decision.isFallbackUsed());
    }

    @Test
    void shouldReturnNoProviderWhenBothAreUnavailable() {

        providerA.setAvailable(false);
        providerB.setAvailable(false);

        Transaction transaction = new Transaction(
                new BigDecimal("500.00"),
                "Capitec",
                Instant.now());

        RouteDecision decision = engine.route(transaction);

        assertNull(decision.getSelectedProvider());
        assertTrue(decision.isFallbackUsed());
    }
}