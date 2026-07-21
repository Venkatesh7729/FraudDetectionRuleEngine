package com.fraud.service;

import com.fraud.dto.TransactionResponseDto;
import com.fraud.entity.Transaction;

public interface FraudEvaluationService {

    /**
     * Evaluate the transaction against all active fraud rules.
     */
    TransactionResponseDto evaluateTransaction(Transaction transaction);

}