package com.northbridge.risk.service;

import com.northbridge.risk.dto.RiskScoreRequest;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class DroolsRuleEngineSimulator {

    public RuleResult evaluate(RiskScoreRequest request) {
        int score = 0;
        List<String> reasons = new ArrayList<>();

        if (request.getAmount() != null && request.getAmount().compareTo(new BigDecimal("100000")) > 0) {
            score += 25;
            reasons.add("High value transaction");
        }
        if (request.isNewDevice()) {
            score += 20;
            reasons.add("Transaction from new device");
        }
        if (request.isBlacklistedDevice()) {
            score += 60;
            reasons.add("Device is blacklisted");
        }
        if (request.isNewBeneficiary()) {
            score += 20;
            reasons.add("Transfer to newly added beneficiary");
        }
        if (request.getVelocityCount() >= 5) {
            score += 25;
            reasons.add("Multiple transactions in short time window");
        }
        if (request.getLocation() != null && request.getHomeCountry() != null
                && !request.getLocation().equalsIgnoreCase(request.getHomeCountry())) {
            score += 20;
            reasons.add("Transaction location is different from customer home country");
        }
        if ("HIGH".equalsIgnoreCase(request.getCustomerRiskCategory())) {
            score += 15;
            reasons.add("Customer already belongs to high risk category");
        }

        score = Math.min(score, 100);
        return new RuleResult(score, reasons);
    }

    public record RuleResult(int score, List<String> reasons) {}
}
