package com.paynestsystem.rules;

import com.paynestsystem.domain.Transaction;
import com.paynestsystem.config.RoutingConfig;
import java.math.BigDecimal;
/**
 * Example rule keyed on amount (Capstone 3 — students define thresholds and behavior).
 */
public class AmountRoutingRule extends AbstractRoutingRule {

    private final RoutingConfig config;

    public AmountRoutingRule(int priority, RoutingConfig config) {
        super(priority);
        this.config = config;
    }

    @Override
    public boolean matches(Transaction transaction) {
        // TODO: Compare transaction.getAmount() against configured thresholds
        if (transaction == null) {
            return false;
        }
        BigDecimal threshold = config.getThresholds()
                .get("lowAmountThreshold");

        if (threshold == null) {
            throw new IllegalStateException(
                    "Low amount threshold is not configured.");
        }
        return transaction.getAmount().compareTo(threshold) <= 0;
    }
}
