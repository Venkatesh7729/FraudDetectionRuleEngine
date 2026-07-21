package com.fraud.dto;

import java.time.LocalDateTime;

import com.fraud.enums.FraudCategory;

import lombok.Data;

@Data
public class FraudResultDto {

    private String transactionId;

    private FraudCategory fraudCategory;

    private String reasonCode;

    private Integer score;

    private String ruleTriggered;

    private LocalDateTime processedTime;

}