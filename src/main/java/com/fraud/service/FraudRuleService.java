package com.fraud.service;

import java.util.List;

import com.fraud.dto.FraudRuleDto;
import com.fraud.entity.FraudRule;

public interface FraudRuleService {

    FraudRuleDto createRule(FraudRuleDto ruleDto);

    FraudRuleDto updateRule(Long id, FraudRuleDto ruleDto);

    void deleteRule(Long id);

    FraudRuleDto getRule(Long id);

    List<FraudRuleDto> getAllRules();

    /**
     * Returns all enabled rules ordered by priority.
     */
    List<FraudRule> getActiveRules();

}