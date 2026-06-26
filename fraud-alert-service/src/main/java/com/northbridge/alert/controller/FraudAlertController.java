package com.northbridge.alert.controller;

import com.northbridge.alert.dto.CreateAlertRequest;
import com.northbridge.alert.entity.FraudAlert;
import com.northbridge.alert.repository.FraudAlertRepository;
import com.northbridge.alert.service.FraudAlertService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fraud-alerts")
public class FraudAlertController {
    private final FraudAlertService service;
    private final FraudAlertRepository repository;

    public FraudAlertController(FraudAlertService service, FraudAlertRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping
    public FraudAlert create(@RequestBody CreateAlertRequest request) { return service.createAlert(request); }

    @GetMapping
    public List<FraudAlert> all() { return repository.findAll(); }

    @GetMapping("/{alertId}")
    public FraudAlert get(@PathVariable String alertId) {
        return repository.findByAlertId(alertId).orElseThrow(() -> new RuntimeException("Alert not found"));
    }

    @PutMapping("/{alertId}/assign")
    public FraudAlert assign(@PathVariable String alertId, @RequestParam String analystId) {
        FraudAlert alert = get(alertId);
        alert.setAssignedTo(analystId);
        alert.setAlertStatus("ASSIGNED");
        return repository.save(alert);
    }

    @PutMapping("/{alertId}/status")
    public FraudAlert updateStatus(@PathVariable String alertId, @RequestParam String status) {
        FraudAlert alert = get(alertId);
        alert.setAlertStatus(status);
        return repository.save(alert);
    }
}
