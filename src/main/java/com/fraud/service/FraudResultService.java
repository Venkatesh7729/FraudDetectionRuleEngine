package com.fraud.service;

import java.util.List;

import com.fraud.dto.FraudResultDto;

public interface FraudResultService {

    FraudResultDto getResult(String transactionId);

    List<FraudResultDto> getAllResults();

}