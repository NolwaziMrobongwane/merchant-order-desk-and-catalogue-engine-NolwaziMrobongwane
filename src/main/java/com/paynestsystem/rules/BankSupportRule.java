package com.paynestsystem.rules;

import com.paynestsystem.domain.Transaction;
import com.paynestsystem.config.RoutingConfig;
import java.util.Set;

/**
 * Example rule based on bank / rail support (Capstone 3 — students maintain allow-lists).
 */
public class BankSupportRule extends AbstractRoutingRule {

    private final RoutingConfig config;

    public BankSupportRule(int priority, RoutingConfig config) {
        super(priority);
        this.config = config;
    }

    @Override
    public boolean matches(Transaction transaction) {
        // TODO: Check transaction.getBank() against supported banks per provider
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
