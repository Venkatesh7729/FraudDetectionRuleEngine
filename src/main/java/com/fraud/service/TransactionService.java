package com.fraud.service;

import java.util.List;

import com.fraud.dto.TransactionRequestDto;
import com.fraud.dto.TransactionResponseDto;

public interface TransactionService {

    /**
     * Process a transaction and evaluate fraud.
     */
    TransactionResponseDto processTransaction(TransactionRequestDto requestDto);

    /**
     * Get transaction by Transaction ID.
     */
    TransactionResponseDto getTransaction(String transactionId);

    /**
     * Get all processed transactions.
     */
    List<TransactionResponseDto> getAllTransactions();

}