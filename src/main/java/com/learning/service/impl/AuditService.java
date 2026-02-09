package com.learning.service.impl;


import com.learning.entity.Audit;
import com.learning.repository.impl.AuditLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditService {

    private final AuditLogRepository repo;

    public AuditService(AuditLogRepository repo) {
        this.repo = repo;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void save(String action, String user, String status, String details) {
        Audit log = new Audit();
        log.setAction(action);
        log.setUsername(user);
        log.setStatus(status);
        log.setDetails(details);

        repo.save(log);
    }
}