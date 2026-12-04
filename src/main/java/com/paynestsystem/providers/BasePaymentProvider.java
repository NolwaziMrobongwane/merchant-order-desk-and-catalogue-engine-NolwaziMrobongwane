package com.paynestsystem.providers;

import com.paynestsystem.domain.Transaction;
import java.util.Set;

/**
 * Shared placeholder for payment providers (Capstone 3 — extend with real behavior).
 */
public abstract class BasePaymentProvider implements PaymentProvider {

    private final String name;
    private final Set<String> supportedBanks;
    private boolean available;

    public BasePaymentProvider(String name, Set<String> supportedBanks) {
        this.name = name;
        this.supportedBanks = supportedBanks;
        this.available = true;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean supportsBank(String bank) {
        return this.supportedBanks.contains(bank);
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public abstract boolean process(Transaction transaction);
}
