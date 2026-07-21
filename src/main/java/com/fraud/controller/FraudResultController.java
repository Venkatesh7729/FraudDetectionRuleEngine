package com.fraud.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fraud.constants.ApiConstants;
import com.fraud.dto.ApiResponse;
import com.fraud.dto.FraudResultDto;
import com.fraud.service.FraudResultService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(ApiConstants.RESULTS)
@RequiredArgsConstructor
@Validated
@Tag(
        name = "Fraud Result API",
        description = "Retrieve fraud detection results"
)
public class FraudResultController {

    private final FraudResultService fraudResultService;

    @GetMapping
    @Operation(summary = "Get all fraud results")
    public ResponseEntity<ApiResponse<List<FraudResultDto>>> getAllResults() {

        List<FraudResultDto> results =
                fraudResultService.getAllResults();

        return ResponseEntity.ok(
                ApiResponse.<List<FraudResultDto>>builder()
                        .success(true)
                        .message("Fraud results retrieved successfully.")
                        .data(results)
                        .build());

    }

    @GetMapping("/{transactionId}")
    @Operation(summary = "Get fraud result by Transaction ID")
    public ResponseEntity<ApiResponse<FraudResultDto>> getResult(
            @PathVariable
            @NotBlank(message = "Transaction ID is required")
            String transactionId) {

        FraudResultDto result =
                fraudResultService.getResult(transactionId);

        return ResponseEntity.ok(
                ApiResponse.<FraudResultDto>builder()
                        .success(true)
                        .message("Fraud result retrieved successfully.")
                        .data(result)
                        .build());

    }

}