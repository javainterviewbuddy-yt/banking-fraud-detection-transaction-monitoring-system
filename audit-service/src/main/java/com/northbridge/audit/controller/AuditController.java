package com.northbridge.audit.controller;

import com.northbridge.audit.entity.AuditLog;
import com.northbridge.audit.repository.AuditLogRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/audit")
public class AuditController {
    private final AuditLogRepository repository;

    public AuditController(AuditLogRepository repository) { this.repository = repository; }

    @PostMapping
    public AuditLog create(@RequestBody AuditLog auditLog) { return repository.save(auditLog); }

    @GetMapping("/reference/{referenceId}")
    public List<AuditLog> byReference(@PathVariable String referenceId) { return repository.findByReferenceId(referenceId); }

    @GetMapping("/user/{userId}")
    public List<AuditLog> byUser(@PathVariable String userId) { return repository.findByUserId(userId); }

    @GetMapping
    public List<AuditLog> all() { return repository.findAll(); }
}
