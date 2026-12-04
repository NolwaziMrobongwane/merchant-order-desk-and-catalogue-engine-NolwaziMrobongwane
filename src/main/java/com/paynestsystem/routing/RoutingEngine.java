package com.paynestsystem.routing;

import com.paynestsystem.domain.Transaction;

/**
 * Chooses a payment provider for a transaction using configured rules (Capstone 3).
 * Defines the contract for selecting a payment
 * provider using the configured routing rules
 */
public interface RoutingEngine {

    /**
     * @param transaction the transaction to route
     * @return the routing decision (provider, audit trail, fallback flag)
     * Evaluates a transaction and returns a routing
     * decision containing the selected provider,
     * reason, applied rules and fallback status.
     */
    RouteDecision route(Transaction transaction);
}
