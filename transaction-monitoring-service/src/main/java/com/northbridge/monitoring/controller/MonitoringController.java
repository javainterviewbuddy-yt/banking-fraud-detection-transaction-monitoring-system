package com.northbridge.monitoring.controller;

import com.northbridge.monitoring.dto.TransactionEvent;
import com.northbridge.monitoring.service.MonitoringService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/monitoring")
public class MonitoringController {
    private final MonitoringService service;

    public MonitoringController(MonitoringService service) { this.service = service; }

    @PostMapping("/evaluate")
    public Map<String, Object> evaluate(@Valid @RequestBody TransactionEvent event) {
        return service.evaluate(event);
    }
}
