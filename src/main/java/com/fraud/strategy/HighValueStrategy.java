package com.fraud.strategy;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.fraud.entity.FraudResult;
import com.fraud.entity.FraudRule;
import com.fraud.entity.Transaction;
import com.fraud.enums.FraudCategory;
import com.fraud.enums.RuleType;

@Component
public class HighValueStrategy implements FraudStrategy {

    @Override
    public RuleType getRuleType() {
        return RuleType.HIGH_VALUE;
    }

    @Override
    public FraudResult evaluate(Transaction transaction,
                                FraudRule rule) {

        if (transaction.getAmount().doubleValue() > rule.getThreshold()) {

            return FraudResult.builder()
                    .transaction(transaction)
                    .fraudCategory(FraudCategory.FRAUD)
                    .reasonCode("HIGH_VALUE_TRANSACTION")
                    .score(100)
                    .ruleTriggered(rule.getRuleName())
                    .processedTime(LocalDateTime.now())
                    .build();
        }

        return null;
    }

}