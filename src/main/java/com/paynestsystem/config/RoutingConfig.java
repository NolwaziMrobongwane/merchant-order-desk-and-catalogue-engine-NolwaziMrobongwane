package com.paynestsystem.config;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;
import java.util.Set;

/**
 * Placeholder for routing configuration (Capstone 3 — load from env/file later).
 */
public class RoutingConfig {

    private List<String> providerPriority;
    private Map<String, BigDecimal> thresholds;
    private Map<String, Set<String>> supportedBanks;
    private String lowAmountProvider = "Provider A";
    private String highAmountProvider = "Provider B";

    public RoutingConfig() {
        this.providerPriority = List.of("Provider A", "Provider B");

        this.thresholds = new HashMap<>();
        thresholds.put("lowAmountThreshold", new BigDecimal("1000.00"));
        thresholds.put("mediumRiskThreshold", new BigDecimal("5000.00"));
        thresholds.put("highRiskThreshold", new BigDecimal("20000.00"));

        this.supportedBanks = new HashMap<>();
        supportedBanks.put("Provider A",
                Set.of("Capitec", "FNB", "Standard Bank"));

        supportedBanks.put("Provider B",
                Set.of("Capitec", "ABSA", "Standard Bank"));
    }

    public List<String> getProviderPriority() {
        return providerPriority;
    }

    public void setProviderPriority(List<String> providerPriority) {
        this.providerPriority = List.copyOf(providerPriority);
    }

    public Map<String, BigDecimal> getThresholds() {
        return thresholds;
    }

    public void setThresholds(Map<String, BigDecimal> thresholds) {
        this.thresholds = thresholds != null ? new HashMap<>(thresholds) : new HashMap<>();
    }
    public Map<String, Set<String>> getSupportedBanks() {
        return supportedBanks;
    }
    public void setSupportedBanks(Map<String, Set<String>> supportedBanks) {
        this.supportedBanks = supportedBanks != null ? new HashMap<>(supportedBanks) : new HashMap<>();
    }
    public String getLowAmountProvider() {
        return lowAmountProvider;
    }

    public void setLowAmountProvider(String lowAmountProvider) {
        this.lowAmountProvider = lowAmountProvider;
    }

    public String getHighAmountProvider() {
        return highAmountProvider;
    }

    public void setHighAmountProvider(String highAmountProvider) {
        this.highAmountProvider = highAmountProvider;
    }
}
