package com.fraud.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fraud.dto.TransactionRequestDto;
import com.fraud.dto.TransactionResponseDto;
import com.fraud.entity.AuditLog;
import com.fraud.entity.Transaction;
import com.fraud.exception.DuplicateTransactionException;
import com.fraud.exception.ResourceNotFoundException;
import com.fraud.mapper.FraudMapper;
import com.fraud.repository.AuditLogRepository;
import com.fraud.repository.FraudResultRepository;
import com.fraud.repository.TransactionRepository;
import com.fraud.util.FraudUtil;
import com.fraud.validation.TransactionValidator;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class TransactionServiceImpl
        implements TransactionService {

    private final TransactionRepository transactionRepository;

    private final AuditLogRepository auditLogRepository;

    private final FraudEvaluationService fraudEvaluationService;

    private final FraudMapper fraudMapper;

    private final TransactionValidator validator;

    private final FraudResultRepository fraudResultRepository;
    @Override
    public TransactionResponseDto processTransaction(
            TransactionRequestDto requestDto) {

        // Validate Request
        validator.validate(requestDto);

        // Generate Idempotency Key
        String key =
                validator.generateIdempotencyKey(requestDto);

        // Duplicate Request Check
        transactionRepository
                .findByIdempotencyKey(key)
                .ifPresent(transaction -> {

                    throw new DuplicateTransactionException(
                            "Duplicate transaction request.");

                });

        // DTO -> Entity
        Transaction transaction =
                fraudMapper.toTransaction(requestDto);

        transaction.setTransactionId(
                FraudUtil.generateTransactionId());

        transaction.setIdempotencyKey(key);

        // Save Transaction
        transaction =
                transactionRepository.save(transaction);

        // Evaluate Fraud
        TransactionResponseDto response =
                fraudEvaluationService
                        .evaluateTransaction(transaction);

        // Audit
        saveAuditLog(transaction);

        return response;

    }


    
    @Override
    @Transactional(readOnly = true)
    public TransactionResponseDto getTransaction(String transactionId) {

        Transaction transaction = transactionRepository
                .findByTransactionId(transactionId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Transaction not found."));

        TransactionResponseDto dto = new TransactionResponseDto();

        dto.setTransactionId(transaction.getTransactionId());
        dto.setStatus(transaction.getStatus().name());

        fraudResultRepository
                .findByTransactionTransactionId(transactionId)
                .ifPresent(result -> {

                	dto.setFraudCategory(result.getFraudCategory());

                    dto.setReasonCode(
                            result.getReasonCode());

                });

        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponseDto> getAllTransactions() {

        return transactionRepository.findAll()
                .stream()
                .map(transaction -> {

                    TransactionResponseDto dto = new TransactionResponseDto();

                    dto.setTransactionId(transaction.getTransactionId());
                    dto.setStatus(transaction.getStatus().name());

                    fraudResultRepository
                            .findByTransactionTransactionId(transaction.getTransactionId())
                            .ifPresent(result -> {

                                dto.setFraudCategory(result.getFraudCategory());
                                dto.setReasonCode(result.getReasonCode());

                            });

                    return dto;

                })
                .collect(Collectors.toList());
    }

    /**
     * Audit Logging
     */
    private void saveAuditLog(
            Transaction transaction) {

        AuditLog log =
                AuditLog.builder()
                        .action("PROCESS_TRANSACTION")
                        .entity("TRANSACTION")
                        .entityId(transaction.getId())
                        .message(
                                "Transaction "
                                        + transaction.getTransactionId()
                                        + " processed successfully.")
                        .createdAt(
                                transaction.getCreatedAt())
                        .build();

        auditLogRepository.save(log);

    }

}