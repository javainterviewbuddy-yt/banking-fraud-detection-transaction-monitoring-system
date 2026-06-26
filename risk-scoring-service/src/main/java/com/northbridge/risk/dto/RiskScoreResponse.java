package com.northbridge.risk.dto;

import java.util.List;

public class RiskScoreResponse {
    private String transactionId;
    private int riskScore;
    private String riskLevel;
    private String decision;
    private List<String> reasons;

    public RiskScoreResponse(String transactionId, int riskScore, String riskLevel, String decision, List<String> reasons) {
        this.transactionId = transactionId;
        this.riskScore = riskScore;
        this.riskLevel = riskLevel;
        this.decision = decision;
        this.reasons = reasons;
    }

    public String getTransactionId() { return transactionId; }
    public int getRiskScore() { return riskScore; }
    public String getRiskLevel() { return riskLevel; }
    public String getDecision() { return decision; }
    public List<String> getReasons() { return reasons; }
}
