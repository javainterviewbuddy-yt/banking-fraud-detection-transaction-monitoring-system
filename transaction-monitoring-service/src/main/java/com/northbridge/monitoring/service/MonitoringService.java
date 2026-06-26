package com.northbridge.monitoring.service;

import com.northbridge.monitoring.dto.RiskScoreResponse;
import com.northbridge.monitoring.dto.TransactionEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class MonitoringService {
    private final RestTemplate restTemplate;
    private final VelocityCounterService velocityCounterService;

    @Value("${services.risk-scoring-url}")
    private String riskScoringUrl;

    @Value("${services.fraud-alert-url}")
    private String fraudAlertUrl;

    public MonitoringService(RestTemplate restTemplate, VelocityCounterService velocityCounterService) {
        this.restTemplate = restTemplate;
        this.velocityCounterService = velocityCounterService;
    }

    public Map<String, Object> evaluate(TransactionEvent event) {
        int velocityCount = velocityCounterService.incrementAndGet(event.getCustomerId());
        Map<String, Object> riskRequest = new HashMap<>();
        riskRequest.put("transactionId", event.getTransactionId());
        riskRequest.put("customerId", event.getCustomerId());
        riskRequest.put("amount", event.getAmount());
        riskRequest.put("currency", event.getCurrency());
        riskRequest.put("channel", event.getChannel());
        riskRequest.put("location", event.getLocation());
        riskRequest.put("homeCountry", event.getHomeCountry());
        riskRequest.put("newDevice", event.isNewDevice());
        riskRequest.put("blacklistedDevice", event.isBlacklistedDevice());
        riskRequest.put("newBeneficiary", event.isNewBeneficiary());
        riskRequest.put("velocityCount", velocityCount);
        riskRequest.put("customerRiskCategory", event.getCustomerRiskCategory() == null ? "MEDIUM" : event.getCustomerRiskCategory());

        RiskScoreResponse response = restTemplate.postForObject(riskScoringUrl, riskRequest, RiskScoreResponse.class);

        if (response != null && "HIGH".equalsIgnoreCase(response.getRiskLevel())) {
            Map<String, Object> alertRequest = new HashMap<>();
            alertRequest.put("transactionId", response.getTransactionId());
            alertRequest.put("customerId", event.getCustomerId());
            alertRequest.put("riskScore", response.getRiskScore());
            alertRequest.put("riskLevel", response.getRiskLevel());
            alertRequest.put("decision", response.getDecision());
            alertRequest.put("reasons", response.getReasons());
            restTemplate.postForObject(fraudAlertUrl, alertRequest, Map.class);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("transactionId", event.getTransactionId());
        result.put("velocityCount", velocityCount);
        result.put("riskResult", response);
        result.put("message", "Transaction evaluated successfully");
        return result;
    }
}
