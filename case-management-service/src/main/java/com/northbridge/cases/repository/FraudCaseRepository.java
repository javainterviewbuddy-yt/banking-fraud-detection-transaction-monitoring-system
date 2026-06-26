package com.northbridge.cases.repository;

import com.northbridge.cases.entity.FraudCase;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FraudCaseRepository extends JpaRepository<FraudCase, Long> {
    Optional<FraudCase> findByCaseId(String caseId);
}
