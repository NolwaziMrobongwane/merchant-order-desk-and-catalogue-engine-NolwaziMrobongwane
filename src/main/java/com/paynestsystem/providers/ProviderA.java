package com.paynestsystem.providers;

import java.util.Set;

/**
 * Simulated payment Provider A.
 */
public class ProviderA extends BasePaymentProvider {

    public ProviderA(Set<String> supportedBanks) {
        super("Provider A", supportedBanks);
    }
}