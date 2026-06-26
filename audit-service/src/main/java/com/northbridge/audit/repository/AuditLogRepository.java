package com.northbridge.audit.repository;

import com.northbridge.audit.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    List<AuditLog> findByReferenceId(String referenceId);
    List<AuditLog> findByUserId(String userId);
}
