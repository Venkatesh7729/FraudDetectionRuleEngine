package com.fraud.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.fraud.constants.ApiConstants;
import com.fraud.dto.ApiResponse;
import com.fraud.dto.TransactionRequestDto;
import com.fraud.dto.TransactionResponseDto;
import com.fraud.service.TransactionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(ApiConstants.TRANSACTIONS)
@RequiredArgsConstructor
@Validated
@Tag(
        name = "Transaction API",
        description = "Fraud Detection Transaction APIs"
)
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    @Operation(summary = "Process a new transaction")
    public ResponseEntity<ApiResponse<TransactionResponseDto>>
    processTransaction(
            @Valid
            @RequestBody
            TransactionRequestDto requestDto) {

        TransactionResponseDto response =
                transactionService
                        .processTransaction(requestDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        ApiResponse.<TransactionResponseDto>builder()
                                .success(true)
                                .message("Transaction processed successfully.")
                                .data(response)
                                .build());

    }

    @GetMapping("/{transactionId}")
    @Operation(summary = "Get transaction by Transaction ID")
    public ResponseEntity<ApiResponse<TransactionResponseDto>>
    getTransaction(
            @PathVariable
            String transactionId) {

        TransactionResponseDto response =
                transactionService
                        .getTransaction(transactionId);

        return ResponseEntity.ok(

                ApiResponse.<TransactionResponseDto>builder()
                        .success(true)
                        .message("Transaction retrieved successfully.")
                        .data(response)
                        .build());

    }

    @GetMapping
    @Operation(summary = "Get all transactions")
    public ResponseEntity<ApiResponse<List<TransactionResponseDto>>>
    getAllTransactions() {

        List<TransactionResponseDto> response =
                transactionService
                        .getAllTransactions();

        return ResponseEntity.ok(

                ApiResponse.<List<TransactionResponseDto>>builder()
                        .success(true)
                        .message("Transactions retrieved successfully.")
                        .data(response)
                        .build());

    }

}