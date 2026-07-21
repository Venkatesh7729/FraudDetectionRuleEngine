package com.fraud.strategy;

import com.fraud.entity.FraudResult;
import com.fraud.entity.FraudRule;
import com.fraud.entity.Transaction;
import com.fraud.enums.RuleType;

public interface FraudStrategy {

    RuleType getRuleType();

    FraudResult evaluate(Transaction transaction,
                         FraudRule rule);

}