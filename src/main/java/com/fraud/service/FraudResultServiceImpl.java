package com.fraud.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fraud.dto.FraudResultDto;
import com.fraud.entity.FraudResult;
import com.fraud.exception.ResourceNotFoundException;
import com.fraud.mapper.FraudMapper;
import com.fraud.repository.FraudResultRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FraudResultServiceImpl
        implements FraudResultService {

    private final FraudResultRepository fraudResultRepository;

    private final FraudMapper fraudMapper;

    @Override
    public FraudResultDto getResult(String transactionId) {

        FraudResult fraudResult =
                fraudResultRepository
                        .findByTransactionTransactionId(transactionId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Fraud result not found for Transaction ID : "
                                                + transactionId));

        return fraudMapper.toDto(fraudResult);

    }

    @Override
    public List<FraudResultDto> getAllResults() {

        return fraudResultRepository
                .findAll()
                .stream()
                .map(fraudMapper::toDto)
                .collect(Collectors.toList());

    }

}