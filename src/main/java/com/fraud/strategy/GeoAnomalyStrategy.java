package com.fraud.strategy;

import java.util.List;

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
public class GeoAnomalyStrategy implements FraudStrategy {

    private final TransactionRepository transactionRepository;

    @Override
    public RuleType getRuleType() {
        return RuleType.GEO_ANOMALY;
    }

    @Override
    public FraudResult evaluate(Transaction transaction,
                                FraudRule rule) {

        List<Transaction> previousTransactions =
                transactionRepository.findTop5ByCustomerIdOrderByCreatedAtDesc(
                        transaction.getCustomerId());

        if (previousTransactions.isEmpty()) {
            return null;
        }

        boolean unusualCountry = previousTransactions.stream()
                .noneMatch(t ->
                        t.getCountry() != null &&
                        t.getCountry().equalsIgnoreCase(transaction.getCountry()));

        if (unusualCountry) {

            return FraudResult.builder()
                    .fraudCategory(FraudCategory.SUSPICIOUS)
                    .reasonCode("GEO_ANOMALY")
                    .score(60)
                    .ruleTriggered(rule.getRuleName())
                    .build();
        }

        return null;
    }

}