package com.fraud.validation;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.fraud.dto.TransactionRequestDto;
import com.fraud.entity.FraudRule;
import com.fraud.exception.InvalidTransactionException;
import com.fraud.util.IdempotencyUtil;

@Component
public class TransactionValidator {

    /**
     * Validate incoming transaction request.
     */
    public void validate(TransactionRequestDto dto) {

        if (dto == null) {
            throw new InvalidTransactionException(
                    "Transaction request cannot be null.");
        }

        if (dto.getCustomerId() == null) {
            throw new InvalidTransactionException(
                    "Customer ID is required.");
        }

        if (dto.getAmount() == null
                || dto.getAmount().compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidTransactionException(
                    "Amount must be greater than zero.");
        }

        if (!StringUtils.hasText(dto.getCurrency())) {
            throw new InvalidTransactionException(
                    "Currency is required.");
        }

        if (!StringUtils.hasText(dto.getCountry())) {
            throw new InvalidTransactionException(
                    "Country is required.");
        }

        if (!StringUtils.hasText(dto.getCity())) {
            throw new InvalidTransactionException(
                    "City is required.");
        }

        if (!StringUtils.hasText(dto.getIpAddress())) {
            throw new InvalidTransactionException(
                    "IP Address is required.");
        }

        if (!StringUtils.hasText(dto.getDeviceId())) {
            throw new InvalidTransactionException(
                    "Device ID is required.");
        }

        if (dto.getTransactionType() == null) {
            throw new InvalidTransactionException(
                    "Transaction type is required.");
        }
    }

    /**
     * Validate fraud rules.
     */
    public void validateRules(List<FraudRule> rules) {

        if (rules == null || rules.isEmpty()) {
            throw new InvalidTransactionException(
                    "No active fraud rules found.");
        }
    }

    /**
     * Validate duplicate request.
     */
    public String generateIdempotencyKey(
            TransactionRequestDto dto) {

        return IdempotencyUtil.generateKey(dto);

    }

}