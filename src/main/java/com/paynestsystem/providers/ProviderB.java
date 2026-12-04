package com.paynestsystem.providers;

import com.paynestsystem.domain.Transaction;
import java.util.Set;

/**
 * Placeholder provider B (Capstone 3 — replace with real API client, timeouts, retries).
 */
public class ProviderB extends BasePaymentProvider {

    public ProviderB(Set<String> supportedBanks) {
        super("ProviderB", supportedBanks);
    }

    @Override
    public boolean process(Transaction transaction) {
        // TODO: Integrate with provider B (auth, idempotency, error mapping)
       if (!isAvailable() || transaction == null) {
            return false;
        }
       if (!supportsBank(transaction.getBank())) {
           return false;
       }
       return true;
    }
}
