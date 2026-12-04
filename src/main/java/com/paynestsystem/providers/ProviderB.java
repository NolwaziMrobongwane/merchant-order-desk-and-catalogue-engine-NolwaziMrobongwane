package com.paynestsystem.providers;

import java.util.Set;

/**
 * Simulated payment Provider B.
 */
public class ProviderB extends BasePaymentProvider {

    public ProviderB(Set<String> supportedBanks) {
        super("Provider B", supportedBanks);
    }
}
