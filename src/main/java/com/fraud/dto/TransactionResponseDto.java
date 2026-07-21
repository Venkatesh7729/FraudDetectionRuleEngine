package com.fraud.dto;

import com.fraud.enums.FraudCategory;
import lombok.Data;

@Data
public class TransactionResponseDto {

    private String transactionId;

    private String status;

    private FraudCategory fraudCategory;

    private String reasonCode;

}