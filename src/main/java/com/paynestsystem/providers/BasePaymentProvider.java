package com.paynestsystem.providers;

import com.paynestsystem.domain.Transaction;
import java.util.Set;

/**
 * Shared behaviour for payment providers (Capstone 4).
 */
public abstract class BasePaymentProvider implements PaymentProvider {

    private final String name;
    private final Set<String> supportedBanks;
    private boolean available;

    public BasePaymentProvider(String name, Set<String> supportedBanks) {
        this.name = name;
        this.supportedBanks = Set.copyOf(supportedBanks);
        this.available = true;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean supportsBank(String bank) {
        return supportedBanks.contains(bank);
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Simulates successful processing when the provider
     * is available and supports the transaction's bank.
     */
    @Override
    public boolean process(Transaction transaction) {
        return transaction != null
                && isAvailable()
                && supportsBank(transaction.getBank());
    }
}
