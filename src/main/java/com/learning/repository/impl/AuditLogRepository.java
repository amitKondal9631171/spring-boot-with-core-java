package com.learning.repository.impl;



import com.learning.entity.Audit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<Audit, Long> {
}