package com.paynestsystem.routing;

import com.paynestsystem.domain.Transaction;

/**
 * Minimal audit hook for routing decisions (Capstone 3 — replace with structured logging).
 */
public class DecisionLogger {

    public void log(Transaction transaction, RouteDecision decision) {

        String providerName = decision.getSelectedProvider() != null
                ? decision.getSelectedProvider().getName()
                : "None";


        System.out.println("[RouteDecision]"
                + " | Timestamp: " + transaction.getTimestamp()
                + " | Amount: R" + transaction.getAmount().toPlainString()
                + " | Bank: " + transaction.getBank()
                + " | Provider: " + providerName
                + " | Reason: " + decision.getReason()
                + " | Applied rules: " + decision.getAppliedRules()
                + " | Fallback used: " + decision.isFallbackUsed()
        );
    }
}
