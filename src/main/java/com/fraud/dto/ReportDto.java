package com.fraud.dto;

import lombok.Data;

@Data
public class ReportDto {

    private long totalTransactions;

    private long safeTransactions;

    private long suspiciousTransactions;

    private long fraudTransactions;

    private double fraudPercentage;

}