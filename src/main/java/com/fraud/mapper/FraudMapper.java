package com.fraud.mapper;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.fraud.dto.FraudResultDto;
import com.fraud.dto.FraudRuleDto;
import com.fraud.dto.TransactionRequestDto;
import com.fraud.dto.TransactionResponseDto;
import com.fraud.entity.FraudResult;
import com.fraud.entity.FraudRule;
import com.fraud.entity.Transaction;
import com.fraud.enums.TransactionStatus;

@Component
public class FraudMapper {

    public Transaction toTransaction(TransactionRequestDto dto) {

        return Transaction.builder()
                .transactionId(UUID.randomUUID().toString())
                .customerId(dto.getCustomerId())
                .merchantId(dto.getMerchantId())
                .amount(dto.getAmount())
                .currency(dto.getCurrency())
                .country(dto.getCountry())
                .city(dto.getCity())
                .ipAddress(dto.getIpAddress())
                .deviceId(dto.getDeviceId())
                .transactionType(dto.getTransactionType())
                .status(TransactionStatus.SUCCESS)
                .createdAt(LocalDateTime.now())
                .build();
    }

    public FraudRule toEntity(FraudRuleDto dto) {

        return FraudRule.builder()
                .ruleName(dto.getRuleName())
                .ruleType(dto.getRuleType())
                .threshold(dto.getThreshold())
                .priority(dto.getPriority())
                .enabled(dto.getEnabled())
                .description(dto.getDescription())
                .build();
    }

    public FraudRuleDto toDto(FraudRule entity) {

        FraudRuleDto dto = new FraudRuleDto();

        dto.setRuleName(entity.getRuleName());
        dto.setRuleType(entity.getRuleType());
        dto.setThreshold(entity.getThreshold());
        dto.setPriority(entity.getPriority());
        dto.setEnabled(entity.getEnabled());
        dto.setDescription(entity.getDescription());

        return dto;
    }

    public FraudResultDto toDto(FraudResult entity) {

        FraudResultDto dto = new FraudResultDto();

        dto.setTransactionId(entity.getTransaction().getTransactionId());
        dto.setFraudCategory(entity.getFraudCategory());
        dto.setReasonCode(entity.getReasonCode());
        dto.setScore(entity.getScore());
        dto.setRuleTriggered(entity.getRuleTriggered());
        dto.setProcessedTime(entity.getProcessedTime());

        return dto;
    }

    public TransactionResponseDto toResponse(FraudResult result) {

        TransactionResponseDto dto = new TransactionResponseDto();

        dto.setTransactionId(result.getTransaction().getTransactionId());
        dto.setStatus(result.getTransaction().getStatus().name());
        dto.setFraudCategory(result.getFraudCategory());
        dto.setReasonCode(result.getReasonCode());

        return dto;
    }

}