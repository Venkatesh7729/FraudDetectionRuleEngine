package com.fraud.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fraud.entity.Transaction;
import com.fraud.enums.TransactionStatus;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

	Optional<Transaction> findByTransactionId(String transactionId);
	
	Optional<Transaction> findByIdempotencyKey(String idempotencyKey);
	
	long countByCustomerIdAndCreatedAtAfter(
	    Long customerId,
	    LocalDateTime createdAt);
	
	long countByCustomerIdAndStatus(
	    Long customerId,
	    TransactionStatus status);
	
	List<Transaction> findTop5ByCustomerIdOrderByCreatedAtDesc(
	    Long customerId);
	}