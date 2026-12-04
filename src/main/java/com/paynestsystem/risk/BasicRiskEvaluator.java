package com.paynestsystem.risk;

import com.paynestsystem.domain.Transaction;
import com.paynestsystem.config.RoutingConfig;
import java.math.BigDecimal;

/**
 * Minimal risk evaluator (Capstone 3 — students add rules and scoring).
 */
public class BasicRiskEvaluator implements RiskEvaluator {

    private final RoutingConfig config;

    public BasicRiskEvaluator(RoutingConfig config) {
        this.config = config;
    }

    @Override
    public RiskLevel evaluate(Transaction transaction) {
        // TODO: Evaluate based on transaction amount
        // TODO: Consider transaction frequency (requires history / session — design it)
        if (transaction == null) {
            throw new IllegalArgumentException("transaction must not be null");
        }

        BigDecimal amount = transaction.getAmount();

        BigDecimal mediumThreshold = config.getThresholds().get("mediumRiskThreshold");

        BigDecimal highThreshold = config.getThresholds().get("highRiskThreshold");

        if (mediumThreshold == null || highThreshold == null
            || mediumThreshold.signum() <= 0 || highThreshold.compareTo(mediumThreshold) <= 0) {
            throw new IllegalStateException("invalid risk threshold configuration.");
        }

        if (amount.compareTo(highThreshold) >= 0) {
            return RiskLevel.HIGH;
        }

        if (amount.compareTo(mediumThreshold) >= 0) {
            return RiskLevel.MEDIUM;
        }
        return RiskLevel.LOW;
    }
}
