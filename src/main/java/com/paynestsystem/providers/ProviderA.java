package com.paynestsystem.providers;

import com.paynestsystem.domain.Transaction;
import java.util.Set;

/**
 * Placeholder provider A (Capstone 3 — replace with real API client, timeouts, retries).
 */
public class ProviderA extends BasePaymentProvider {

    public ProviderA(Set<String> supportedBanks) {
        super("Provider A", supportedBanks);
    }

    @Override
    public boolean process(Transaction transaction) {
        // TODO: Integrate with provider A (auth, idempotency, error mapping)
        if (!isAvailable() || transaction == null) {
            return false;
        }
        if (!supportsBank(transaction.getBank())) {
            return false;
        }
        return true;
    }
}
