package com.paynestsystem.routing;

import com.paynestsystem.domain.Transaction;
import com.paynestsystem.providers.PaymentProvider;
import com.paynestsystem.rules.RoutingRule;
import com.paynestsystem.config.RoutingConfig;
import com.paynestsystem.rules.BankSupportRule;
import com.paynestsystem.rules.AmountRoutingRule;
import com.paynestsystem.rules.FallbackRule;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

/**
 * Selects payment providers using configured routing
 * rules and fallback policies
 */
public class DefaultRoutingEngine implements RoutingEngine {

    private final List<RoutingRule> rules;
    private final List<PaymentProvider> providers;
    private final RoutingConfig config;

    public DefaultRoutingEngine(List<RoutingRule> rules, List<PaymentProvider> providers, RoutingConfig config) {
        this.rules = new ArrayList<>(rules);
        this.providers = List.copyOf(providers);
        this.config = config;

        //lower priority numbers are evaluated first.
        this.rules.sort(Comparator.comparing(RoutingRule::priority)
        .thenComparing(RoutingRule::getName));
    }

    @Override
    public RouteDecision route(Transaction transaction) {
        // TODO: Apply rules in priority order (sort by RoutingRule.priority())
        if (transaction == null) {
            throw new IllegalArgumentException("Transaction must not be null");
        }
        List<String> appliedRules = new ArrayList<>();

        String bank = transaction.getBank();
        String preferredProvider = null;

        for (RoutingRule rule : rules) {
            if (rule instanceof BankSupportRule) {
                appliedRules.add(rule.getName());
                if (!rule.matches(transaction)) {
                    return new RouteDecision(
                            null,
                            "Unsupported bank: " + bank,
                            appliedRules,
                            false);
                }
            }
            if (rule instanceof AmountRoutingRule) {
                appliedRules.add(rule.getName());
                preferredProvider = rule.matches(transaction)
                        ? config.getLowAmountProvider()
                        : config.getHighAmountProvider();
                PaymentProvider provider =
                        findEligibleProvider(preferredProvider, bank);

                if (provider != null) {
                    return new RouteDecision(
                            provider,
                            "Amount policy prefers "
                                    + preferredProvider
                                    + "; bank supported and provider available.",
                            appliedRules,
                            false);
                }
            }
            if  (rule instanceof FallbackRule && rule.matches(transaction)) {
                appliedRules.add(rule.getName());

                for (String providerName : config.getProviderPriority()) {
                    PaymentProvider provider = findEligibleProvider(providerName, bank);

                    if (provider != null) {
                        return new RouteDecision(
                                provider,
                                "Fallback used because "
                                + preferredProvider
                                + " is not eligible or available.",
                                appliedRules,
                                true);
                    }
                }
                return new RouteDecision(
                        null,
                        "Fallback attempted: no eligible provider available.",
                        appliedRules,
                        true);
            }
        }
        return new RouteDecision(
                null,
                "No applicable routing policy found.",
                appliedRules,
                false);
    }
    private PaymentProvider findEligibleProvider(String providerName, String bank) {
        for (PaymentProvider provider : providers) {
            if (provider.getName().equals(providerName)
                    && provider.supportsBank(bank)
                    && provider.isAvailable()) {
                return provider;
        }
    }
        return null;
    }
}
