package com.northbridge.ingestion.controller;

import com.northbridge.ingestion.dto.TransactionEventRequest;
import com.northbridge.ingestion.entity.TransactionEventEntity;
import com.northbridge.ingestion.repository.TransactionEventRepository;
import com.northbridge.ingestion.service.TransactionIngestionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transactions")
public class TransactionIngestionController {
    private final TransactionIngestionService service;
    private final TransactionEventRepository repository;

    public TransactionIngestionController(TransactionIngestionService service, TransactionEventRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping("/ingest")
    public Map<String, Object> ingest(@Valid @RequestBody TransactionEventRequest request) {
        return service.ingest(request);
    }

    @GetMapping
    public List<TransactionEventEntity> all() {
        return repository.findAll();
    }

    @GetMapping("/{transactionId}")
    public TransactionEventEntity get(@PathVariable String transactionId) {
        return repository.findByTransactionId(transactionId).orElseThrow(() -> new RuntimeException("Transaction not found"));
    }
}
