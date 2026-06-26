package com.northbridge.risk.service;

import com.northbridge.risk.dto.RiskScoreRequest;
import com.northbridge.risk.dto.RiskScoreResponse;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class RiskScoringServiceTest {

    @Test
    void highAmountNewDeviceNewBeneficiaryShouldBeHighRisk() {
        RiskScoringService service = new RiskScoringService(new DroolsRuleEngineSimulator());
        RiskScoreRequest request = new RiskScoreRequest();
        request.setTransactionId("TXN-TEST-1");
        request.setCustomerId("CUST1001");
        request.setAmount(new BigDecimal("250000"));
        request.setNewDevice(true);
        request.setNewBeneficiary(true);
        request.setVelocityCount(5);
        request.setLocation("Singapore");
        request.setHomeCountry("Australia");

        RiskScoreResponse response = service.calculate(request);

        assertEquals("HIGH", response.getRiskLevel());
        assertEquals("BLOCK_AND_CREATE_ALERT", response.getDecision());
        assertTrue(response.getRiskScore() > 70);
    }
}
