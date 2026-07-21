package com.fraud.strategy;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.fraud.enums.RuleType;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class StrategyFactory {

    private final List<FraudStrategy> strategies;

    private final Map<RuleType, FraudStrategy> strategyMap =
            new EnumMap<>(RuleType.class);

    @PostConstruct
    public void init() {

        for (FraudStrategy strategy : strategies) {

            strategyMap.put(strategy.getRuleType(), strategy);

        }

    }

    public FraudStrategy getStrategy(RuleType ruleType) {

        return strategyMap.get(ruleType);

    }

}