package com.fraud.strategy;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.fraud.entity.FraudResult;
import com.fraud.entity.FraudRule;
import com.fraud.entity.Transaction;
import com.fraud.enums.FraudCategory;
import com.fraud.enums.RuleType;
import com.fraud.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class FrequentTransactionStrategy
        implements FraudStrategy {

    private final TransactionRepository transactionRepository;

    @Override
    public RuleType getRuleType() {
        return RuleType.FREQUENT_TRANSACTION;
    }

    @Override
    public FraudResult evaluate(
            Transaction transaction,
            FraudRule rule) {

        LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);

        long count = transactionRepository
                .countByCustomerIdAndCreatedAtAfter(
                        transaction.getCustomerId(),
                        oneHourAgo);

        if (count >= rule.getThreshold()) {

            return FraudResult.builder()
                    .fraudCategory(FraudCategory.SUSPICIOUS)
                    .reasonCode("FREQUENT_TRANSACTION")
                    .score(70)
                    .ruleTriggered(rule.getRuleName())
                    .build();
        }

        return FraudResult.builder()
                .fraudCategory(FraudCategory.SAFE)
                .score(0)
                .reasonCode("RULE_NOT_TRIGGERED")
                .ruleTriggered(rule.getRuleName())
                .build();
    }

}