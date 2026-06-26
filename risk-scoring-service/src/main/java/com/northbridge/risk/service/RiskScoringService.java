package com.northbridge.risk.service;

import com.northbridge.risk.dto.RiskScoreRequest;
import com.northbridge.risk.dto.RiskScoreResponse;
import org.springframework.stereotype.Service;

@Service
public class RiskScoringService {
    private final DroolsRuleEngineSimulator ruleEngine;

    public RiskScoringService(DroolsRuleEngineSimulator ruleEngine) {
        this.ruleEngine = ruleEngine;
    }

    public RiskScoreResponse calculate(RiskScoreRequest request) {
        DroolsRuleEngineSimulator.RuleResult result = ruleEngine.evaluate(request);
        int score = result.score();
        String level;
        String decision;

        if (score <= 30) {
            level = "LOW";
            decision = "ALLOW";
        } else if (score <= 70) {
            level = "MEDIUM";
            decision = "CUSTOMER_VERIFICATION_REQUIRED";
        } else {
            level = "HIGH";
            decision = "BLOCK_AND_CREATE_ALERT";
        }

        return new RiskScoreResponse(request.getTransactionId(), score, level, decision, result.reasons());
    }
}
