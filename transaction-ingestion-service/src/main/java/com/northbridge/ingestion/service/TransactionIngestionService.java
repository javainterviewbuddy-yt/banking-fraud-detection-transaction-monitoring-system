package com.northbridge.ingestion.service;

import com.northbridge.ingestion.dto.TransactionEventRequest;
import com.northbridge.ingestion.entity.TransactionEventEntity;
import com.northbridge.ingestion.repository.TransactionEventRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class TransactionIngestionService {
    private final TransactionEventRepository repository;
    private final PulsarEventPublisher eventPublisher;
    private final RestTemplate restTemplate;

    @Value("${services.monitoring-url}")
    private String monitoringUrl;

    public TransactionIngestionService(TransactionEventRepository repository, PulsarEventPublisher eventPublisher, RestTemplate restTemplate) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
        this.restTemplate = restTemplate;
    }

    public Map<String, Object> ingest(TransactionEventRequest request) {
        if (repository.findByTransactionId(request.getTransactionId()).isPresent()) {
            return Map.of("status", "DUPLICATE", "message", "Transaction event already received", "transactionId", request.getTransactionId());
        }

        TransactionEventEntity entity = new TransactionEventEntity();
        entity.setTransactionId(request.getTransactionId());
        entity.setCustomerId(request.getCustomerId());
        entity.setAccountNumber(request.getAccountNumber());
        entity.setAmount(request.getAmount());
        entity.setCurrency(request.getCurrency());
        entity.setChannel(request.getChannel());
        entity.setDeviceId(request.getDeviceId());
        entity.setLocation(request.getLocation());
        entity.setEventStatus("RECEIVED");
        repository.save(entity);

        eventPublisher.publish("transaction.incoming.topic", request);

        try {
            Object monitoringResult = restTemplate.postForObject(monitoringUrl, request, Object.class);
            entity.setEventStatus("EVALUATED");
            repository.save(entity);
            return Map.of("status", "SUCCESS", "transactionId", request.getTransactionId(), "monitoringResult", monitoringResult);
        } catch (Exception ex) {
            entity.setEventStatus("PENDING_MONITORING");
            repository.save(entity);
            return Map.of("status", "PENDING", "transactionId", request.getTransactionId(), "message", "Stored transaction but monitoring service not available: " + ex.getMessage());
        }
    }
}
