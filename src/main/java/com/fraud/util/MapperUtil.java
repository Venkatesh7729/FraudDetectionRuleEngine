package com.fraud.util;

import com.fraud.dto.FraudRuleDto;
import com.fraud.entity.FraudRule;

public final class MapperUtil {

    private MapperUtil() {
    }

    public static void updateRule(FraudRule rule,
                                  FraudRuleDto dto) {

        rule.setRuleName(dto.getRuleName());
        rule.setRuleType(dto.getRuleType());
        rule.setThreshold(dto.getThreshold());
        rule.setPriority(dto.getPriority());
        rule.setEnabled(dto.getEnabled());
        rule.setDescription(dto.getDescription());

    }

}