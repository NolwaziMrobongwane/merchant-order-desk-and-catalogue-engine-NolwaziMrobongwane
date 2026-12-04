package com.paynestsystem.routing;

import com.paynestsystem.providers.PaymentProvider;
import java.util.List;

/**
 * Stores the outcome of a payment routing decision
 * for auditing and reporting
 */
public class RouteDecision {

    private final PaymentProvider selectedProvider;
    private final String reason;
    private final List<String> appliedRules;
    private final boolean fallbackUsed;

    public RouteDecision(
            PaymentProvider selectedProvider,
            String reason,
            List<String> appliedRules,
            boolean fallbackUsed) {
        this.selectedProvider = selectedProvider;
        this.reason = reason;
        this.appliedRules = appliedRules != null
                ? List.copyOf(appliedRules)
                : List.of();
        this.fallbackUsed = fallbackUsed;
    }

    public PaymentProvider getSelectedProvider() {
        return selectedProvider;
    }

    public String getReason() {
        return reason;
    }

    public List<String> getAppliedRules() {
        return appliedRules;
    }

    public boolean isFallbackUsed() {
        return fallbackUsed;
    }
}
