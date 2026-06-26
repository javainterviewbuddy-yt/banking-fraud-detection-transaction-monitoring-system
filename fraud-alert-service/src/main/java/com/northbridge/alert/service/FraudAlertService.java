package com.northbridge.alert.service;

import com.northbridge.alert.dto.CreateAlertRequest;
import com.northbridge.alert.entity.FraudAlert;
import com.northbridge.alert.repository.FraudAlertRepository;
import org.springframework.stereotype.Service;

import java.util.StringJoiner;
import java.util.UUID;

@Service
public class FraudAlertService {
    private final FraudAlertRepository repository;

    public FraudAlertService(FraudAlertRepository repository) { this.repository = repository; }

    public FraudAlert createAlert(CreateAlertRequest request) {
        return repository.findByTransactionId(request.getTransactionId())
                .orElseGet(() -> {
                    FraudAlert alert = new FraudAlert();
                    alert.setAlertId("ALERT-" + UUID.randomUUID());
                    alert.setTransactionId(request.getTransactionId());
                    alert.setCustomerId(request.getCustomerId());
                    alert.setAlertType("TRANSACTION_FRAUD_RISK");
                    alert.setRiskScore(request.getRiskScore());
                    alert.setAlertStatus("ALERT_CREATED");
                    alert.setAlertReason(request.getReasons() == null ? "High risk transaction" : String.join(", ", request.getReasons()));
                    return repository.save(alert);
                });
    }
}
