package com.fraud.dto;

import com.fraud.enums.RuleType;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class FraudRuleDto {

    @NotBlank
    private String ruleName;

    @NotNull
    private RuleType ruleType;

    @NotNull
    private Double threshold;

    @NotNull
    private Integer priority;

    @NotNull
    private Boolean enabled;

    private String description;

}