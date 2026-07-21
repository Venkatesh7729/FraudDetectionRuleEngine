package com.fraud.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fraud.dto.TransactionResponseDto;
import com.fraud.entity.FraudResult;
import com.fraud.entity.FraudRule;
import com.fraud.entity.Transaction;
import com.fraud.enums.FraudCategory;
import com.fraud.mapper.FraudMapper;
import com.fraud.repository.FraudResultRepository;
import com.fraud.strategy.FraudStrategy;
import com.fraud.strategy.StrategyFactory;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class FraudEvaluationServiceImpl
        implements FraudEvaluationService {

    private final FraudRuleService fraudRuleService;

    private final FraudResultRepository fraudResultRepository;

    private final StrategyFactory strategyFactory;

    private final FraudMapper fraudMapper;

    @Override
    public TransactionResponseDto evaluateTransaction(
            Transaction transaction) {

        // Load active rules
        List<FraudRule> rules =
                fraudRuleService.getActiveRules();

        FraudResult finalResult = null;

        // Execute rules in priority order
        for (FraudRule rule : rules) {

            FraudStrategy strategy =
                    strategyFactory.getStrategy(
                            rule.getRuleType());

            if (strategy == null) {
                continue;
            }

            FraudResult result =
                    strategy.evaluate(transaction, rule);

            if (result != null) {

                // Choose highest severity result
                if (finalResult == null
                        || isHigherSeverity(
                        result.getFraudCategory(),
                        finalResult.getFraudCategory())) {

                    finalResult = result;
                }
            }
        }

        // No rule triggered
        if (finalResult == null) {

            finalResult = FraudResult.builder()
                    .transaction(transaction)
                    .fraudCategory(FraudCategory.SAFE)
                    .reasonCode("NO_RULE_TRIGGERED")
                    .score(0)
                    .ruleTriggered("NONE")
                    .processedTime(LocalDateTime.now())
                    .build();
        }

     // Ensure required fields are set
        finalResult.setTransaction(transaction);

        if (finalResult.getProcessedTime() == null) {
            finalResult.setProcessedTime(LocalDateTime.now());
        }

        // Save fraud result
        finalResult = fraudResultRepository.save(finalResult);
        
        // Return response
        return fraudMapper.toResponse(finalResult);
    }

    /**
     * Severity order:
     * FRAUD > SUSPICIOUS > SAFE
     */
    private boolean isHigherSeverity(
            FraudCategory current,
            FraudCategory existing) {

        return getSeverity(current)
                > getSeverity(existing);

    }

    private int getSeverity(FraudCategory category) {

        return switch (category) {

            case SAFE -> 1;

            case SUSPICIOUS -> 2;

            case FRAUD -> 3;

        };
    }

}