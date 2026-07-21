package com.fraud.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.fraud.constants.ApiConstants;
import com.fraud.dto.ApiResponse;
import com.fraud.dto.FraudRuleDto;
import com.fraud.service.FraudRuleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(ApiConstants.RULES)
@RequiredArgsConstructor
@Validated
@Tag(
        name = "Fraud Rule API",
        description = "Manage Fraud Detection Rules"
)
public class FraudRuleController {

    private final FraudRuleService fraudRuleService;

    @PostMapping
    @Operation(summary = "Create Fraud Rule")
    public ResponseEntity<ApiResponse<FraudRuleDto>>
    createRule(
            @Valid
            @RequestBody
            FraudRuleDto dto) {

        FraudRuleDto response =
                fraudRuleService.createRule(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<FraudRuleDto>builder()
                        .success(true)
                        .message("Fraud rule created successfully.")
                        .data(response)
                        .build());

    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Fraud Rule")
    public ResponseEntity<ApiResponse<FraudRuleDto>>
    updateRule(
            @PathVariable Long id,
            @Valid
            @RequestBody FraudRuleDto dto) {

        FraudRuleDto response =
                fraudRuleService.updateRule(id, dto);

        return ResponseEntity.ok(
                ApiResponse.<FraudRuleDto>builder()
                        .success(true)
                        .message("Fraud rule updated successfully.")
                        .data(response)
                        .build());

    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Fraud Rule")
    public ResponseEntity<ApiResponse<Void>>
    deleteRule(
            @PathVariable Long id) {

        fraudRuleService.deleteRule(id);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .message("Fraud rule deleted successfully.")
                        .build());

    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Fraud Rule by ID")
    public ResponseEntity<ApiResponse<FraudRuleDto>>
    getRule(
            @PathVariable Long id) {

        FraudRuleDto response =
                fraudRuleService.getRule(id);

        return ResponseEntity.ok(
                ApiResponse.<FraudRuleDto>builder()
                        .success(true)
                        .message("Fraud rule retrieved successfully.")
                        .data(response)
                        .build());

    }

    @GetMapping
    @Operation(summary = "Get All Fraud Rules")
    public ResponseEntity<ApiResponse<List<FraudRuleDto>>>
    getAllRules() {

        List<FraudRuleDto> response =
                fraudRuleService.getAllRules();

        return ResponseEntity.ok(
                ApiResponse.<List<FraudRuleDto>>builder()
                        .success(true)
                        .message("Fraud rules retrieved successfully.")
                        .data(response)
                        .build());

    }

}