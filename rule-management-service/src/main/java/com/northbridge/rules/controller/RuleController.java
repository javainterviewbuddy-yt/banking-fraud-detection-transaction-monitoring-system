package com.northbridge.rules.controller;

import com.northbridge.rules.entity.FraudRule;
import com.northbridge.rules.repository.FraudRuleRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rules")
public class RuleController {
    private final FraudRuleRepository repository;

    public RuleController(FraudRuleRepository repository) { this.repository = repository; }

    @PostMapping
    public FraudRule create(@RequestBody FraudRule rule) {
        if (rule.getStatus() == null) rule.setStatus("ACTIVE");
        return repository.save(rule);
    }

    @GetMapping
    public List<FraudRule> all() { return repository.findAll(); }

    @GetMapping("/{ruleId}")
    public FraudRule get(@PathVariable Long ruleId) {
        return repository.findById(ruleId).orElseThrow(() -> new RuntimeException("Rule not found"));
    }

    @PutMapping("/{ruleId}/activate")
    public FraudRule activate(@PathVariable Long ruleId) {
        FraudRule rule = get(ruleId);
        rule.setStatus("ACTIVE");
        return repository.save(rule);
    }

    @PutMapping("/{ruleId}/deactivate")
    public FraudRule deactivate(@PathVariable Long ruleId) {
        FraudRule rule = get(ruleId);
        rule.setStatus("INACTIVE");
        return repository.save(rule);
    }
}
