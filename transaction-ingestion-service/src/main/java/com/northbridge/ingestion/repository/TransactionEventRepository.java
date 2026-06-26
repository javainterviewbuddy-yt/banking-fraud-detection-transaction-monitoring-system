package com.northbridge.ingestion.repository;

import com.northbridge.ingestion.entity.TransactionEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TransactionEventRepository extends JpaRepository<TransactionEventEntity, Long> {
    Optional<TransactionEventEntity> findByTransactionId(String transactionId);
}
