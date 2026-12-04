package com.paynestsystem.risk;

import com.paynestsystem.config.RoutingConfig;
import com.paynestsystem.domain.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class BasicRiskEvaluatorTest {

    private RiskEvaluator evaluator;

    @BeforeEach
    void setUp() {
        evaluator = new BasicRiskEvaluator(new RoutingConfig());
    }

    private Transaction createTransaction(String amount) {
        return new Transaction(
                new BigDecimal(amount),
                "Capitec",
                Instant.now());
    }

    @Test
    void shouldReturnLowRisk() {
        assertEquals(RiskLevel.LOW,
                evaluator.evaluate(createTransaction("4999.99")));
    }

    @Test
    void shouldReturnMediumRiskAtThreshold() {
        assertEquals(RiskLevel.MEDIUM,
                evaluator.evaluate(createTransaction("5000.00")));
    }

    @Test
    void shouldReturnMediumRiskBelowHighThreshold() {
        assertEquals(RiskLevel.MEDIUM,
                evaluator.evaluate(createTransaction("19999.99")));
    }

    @Test
    void shouldReturnHighRiskAtThreshold() {
        assertEquals(RiskLevel.HIGH,
                evaluator.evaluate(createTransaction("20000.00")));
    }

    @Test
    void shouldReturnHighRiskAboveThreshold() {
        assertEquals(RiskLevel.HIGH,
                evaluator.evaluate(createTransaction("25000.00")));
    }

    @Test
    void shouldRejectNullTransaction() {
        assertThrows(IllegalArgumentException.class,
                () -> evaluator.evaluate(null));
    }
}