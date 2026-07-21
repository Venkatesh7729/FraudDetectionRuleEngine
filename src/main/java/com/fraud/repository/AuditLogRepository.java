package com.fraud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fraud.entity.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

}