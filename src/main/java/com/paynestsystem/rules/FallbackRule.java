package com.paynestsystem.rules;

import com.paynestsystem.domain.Transaction;
import com.paynestsystem.config.RoutingConfig;
import java.util.Set;

/**
 * Fallback when no primary rule matches (Capstone 3 — students define when this applies).
 */
public class FallbackRule extends AbstractRoutingRule {

    private final RoutingConfig config;

    public FallbackRule(int priority, RoutingConfig config) {
        super(priority);
        this.config = config;
    }

    @Override
    public boolean matches(Transaction transaction) {
        // TODO: Return true when fallback routing should apply
        if (transaction == null) {
            return false;
        }
        for (Set<String> banks : config.getSupportedBanks().values()) {
            if (banks.contains(transaction.getBank())) {
                return true;
            }
        }
        return false;
    }
}
