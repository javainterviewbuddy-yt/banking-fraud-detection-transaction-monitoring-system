package com.northbridge.risk.controller;

import com.northbridge.risk.dto.RiskScoreRequest;
import com.northbridge.risk.dto.RiskScoreResponse;
import com.northbridge.risk.service.RiskScoringService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/risk-score")
public class RiskScoringController {
    private final RiskScoringService riskScoringService;

    public RiskScoringController(RiskScoringService riskScoringService) {
        this.riskScoringService = riskScoringService;
    }

    @PostMapping("/calculate")
    public RiskScoreResponse calculate(@Valid @RequestBody RiskScoreRequest request) {
        return riskScoringService.calculate(request);
    }
}
