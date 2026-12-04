package com.paynestsystem.app;

import com.paynestsystem.config.RoutingConfig;
import com.paynestsystem.domain.Transaction;
import com.paynestsystem.providers.ProviderA;
import com.paynestsystem.providers.ProviderB;
import com.paynestsystem.routing.*;
import com.paynestsystem.rules.*;
import com.paynestsystem.risk.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class RoutingDemo {

    public static void main(String[] args) {

        RoutingConfig config = new RoutingConfig();

        ProviderA providerA = new ProviderA(
                config.getSupportedBanks().get("Provider A"));

        ProviderB providerB = new ProviderB(
                config.getSupportedBanks().get("Provider B"));

        RoutingEngine engine = new DefaultRoutingEngine(
                List.of(
                        new BankSupportRule(10, config),
                        new AmountRoutingRule(20, config),
                        new FallbackRule(30, config)
                ),
                List.of(providerA, providerB),
                config
        );

        RiskEvaluator evaluator = new BasicRiskEvaluator(config);
        DecisionLogger logger = new DecisionLogger();

        System.out.println("=== PAYNEST ROUTING DEMO ===");

        System.out.println("\nScenario 1: Low amount");
        demonstrate("500.00", "Capitec", engine, evaluator, logger);

        System.out.println("\nScenario 2: Unsupported bank");
        demonstrate("500.00", "Unknown Bank", engine, evaluator, logger);

        System.out.println("\nScenario 3: Provider A unavailable");
        providerA.setAvailable(false);
        demonstrate("500.00", "Capitec", engine, evaluator, logger);

        System.out.println("\nScenario 4: High-risk transaction");
        providerA.setAvailable(true);
        demonstrate("25000.00", "Capitec", engine, evaluator, logger);
    }

    private static void demonstrate(
            String amount,
            String bank,
            RoutingEngine engine,
            RiskEvaluator evaluator,
            DecisionLogger logger) {

        Transaction transaction = new Transaction(
                new BigDecimal(amount),
                bank,
                Instant.now());

        RiskLevel risk = evaluator.evaluate(transaction);
        RouteDecision decision = engine.route(transaction);

        logger.log(transaction, decision);

        System.out.println("Risk level: " + risk);
    }
}