package com.northbridge.alert.repository;

import com.northbridge.alert.entity.FraudAlert;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FraudAlertRepository extends JpaRepository<FraudAlert, Long> {
    Optional<FraudAlert> findByAlertId(String alertId);
    Optional<FraudAlert> findByTransactionId(String transactionId);
}
