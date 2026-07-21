package com.fraud.repository;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fraud.entity.FraudResult;
import com.fraud.enums.FraudCategory;

public interface FraudResultRepository
        extends JpaRepository<FraudResult, Long> {

    Optional<FraudResult> findByTransactionTransactionId(
            String transactionId);

    long countByFraudCategory(
            FraudCategory fraudCategory);

    long countByProcessedTimeBetween(
            LocalDateTime start,
            LocalDateTime end);

    long countByFraudCategoryAndProcessedTimeBetween(
            FraudCategory fraudCategory,
            LocalDateTime start,
            LocalDateTime end);

}