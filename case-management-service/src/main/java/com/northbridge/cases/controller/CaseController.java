package com.northbridge.cases.controller;

import com.northbridge.cases.entity.FraudCase;
import com.northbridge.cases.repository.FraudCaseRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/cases")
public class CaseController {
    private final FraudCaseRepository repository;

    public CaseController(FraudCaseRepository repository) { this.repository = repository; }

    @PostMapping
    public FraudCase create(@RequestBody FraudCase fraudCase) {
        fraudCase.setCaseId("CASE-" + UUID.randomUUID());
        fraudCase.setCaseStatus("OPEN");
        return repository.save(fraudCase);
    }

    @GetMapping
    public List<FraudCase> all() { return repository.findAll(); }

    @GetMapping("/{caseId}")
    public FraudCase get(@PathVariable String caseId) {
        return repository.findByCaseId(caseId).orElseThrow(() -> new RuntimeException("Case not found"));
    }

    @PutMapping("/{caseId}/decision")
    public FraudCase decision(@PathVariable String caseId, @RequestParam String decision, @RequestParam String notes) {
        FraudCase fraudCase = get(caseId);
        fraudCase.setDecision(decision);
        fraudCase.setInvestigationNotes(notes);
        fraudCase.setCaseStatus("DECISION_ADDED");
        return repository.save(fraudCase);
    }

    @PutMapping("/{caseId}/close")
    public FraudCase close(@PathVariable String caseId, @RequestParam String closedBy) {
        FraudCase fraudCase = get(caseId);
        fraudCase.setCaseStatus("CLOSED");
        fraudCase.setClosedBy(closedBy);
        fraudCase.setClosedAt(LocalDateTime.now());
        return repository.save(fraudCase);
    }
}
