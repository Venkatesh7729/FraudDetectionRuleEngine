package com.fraud.service;

import com.fraud.dto.ReportDto;

public interface ReportService {

    /**
     * Returns fraud summary report.
     */
    ReportDto getFraudSummary();

}