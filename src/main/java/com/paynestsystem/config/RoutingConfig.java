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

    public RoutingConfig() {
        this.providerPriority = List.of();
        this.thresholds = new HashMap<>();
        this.supportedBanks = new HashMap<>();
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
}
