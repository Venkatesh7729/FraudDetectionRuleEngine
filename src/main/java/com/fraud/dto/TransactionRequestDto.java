package com.fraud.dto;

import java.math.BigDecimal;

import com.fraud.enums.TransactionType;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TransactionRequestDto {

    @NotNull
    private Long customerId;

    private Long merchantId;

    @NotNull
    @DecimalMin("1.0")
    private BigDecimal amount;

    @NotBlank
    private String currency;

    @NotBlank
    private String country;

    @NotBlank
    private String city;

    @NotBlank
    private String ipAddress;

    @NotBlank
    private String deviceId;

    @NotNull
    private TransactionType transactionType;

}