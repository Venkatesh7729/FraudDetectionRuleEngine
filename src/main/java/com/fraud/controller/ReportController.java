package com.fraud.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fraud.constants.ApiConstants;
import com.fraud.dto.ApiResponse;
import com.fraud.dto.ReportDto;
import com.fraud.service.ReportService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(ApiConstants.REPORTS)
@RequiredArgsConstructor
@Validated
@Tag(
        name = "Report API",
        description = "Fraud Detection Reporting APIs"
)
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/fraud-summary")
    @Operation(summary = "Get Fraud Summary Report")
    public ResponseEntity<ApiResponse<ReportDto>>
    getFraudSummary() {

        ReportDto report =
                reportService.getFraudSummary();

        return ResponseEntity.ok(

                ApiResponse.<ReportDto>builder()
                        .success(true)
                        .message("Fraud summary generated successfully.")
                        .data(report)
                        .build());

    }

}