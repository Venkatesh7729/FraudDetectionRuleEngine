package com.fraud.strategy;

import org.springframework.stereotype.Component;

import com.fraud.entity.FraudResult;
import com.fraud.entity.FraudRule;
import com.fraud.entity.Transaction;
import com.fraud.enums.FraudCategory;
import com.fraud.enums.RuleType;
import com.fraud.enums.TransactionStatus;
import com.fraud.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class RepeatedFailureStrategy implements FraudStrategy {

    private final TransactionRepository transactionRepository;

    @Override
    public RuleType getRuleType() {
        return RuleType.REPEATED_FAILURE;
    }

    @Override
    public FraudResult evaluate(Transaction transaction,
                                FraudRule rule) {

        long failedCount =
                transactionRepository.countByCustomerIdAndStatus(
                        transaction.getCustomerId(),
                        TransactionStatus.FAILED);

        if (failedCount >= rule.getThreshold().longValue()) {

            return FraudResult.builder()
                    .fraudCategory(FraudCategory.FRAUD)
                    .reasonCode("REPEATED_FAILURE")
                    .score(90)
                    .ruleTriggered(rule.getRuleName())
                    .build();
        }

        return null;
    }

}