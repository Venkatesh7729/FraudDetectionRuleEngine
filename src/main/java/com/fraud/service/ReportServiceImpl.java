package com.fraud.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fraud.dto.ReportDto;
import com.fraud.enums.FraudCategory;
import com.fraud.repository.FraudResultRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReportServiceImpl
        implements ReportService {

    private final FraudResultRepository fraudResultRepository;

    @Override
    public ReportDto getFraudSummary() {

        long safe =
                fraudResultRepository.countByFraudCategory(
                        FraudCategory.SAFE);

        long suspicious =
                fraudResultRepository.countByFraudCategory(
                        FraudCategory.SUSPICIOUS);

        long fraud =
                fraudResultRepository.countByFraudCategory(
                        FraudCategory.FRAUD);

        long total =
                safe + suspicious + fraud;

        double fraudPercentage = 0.0;

        if (total > 0) {

            fraudPercentage =
                    BigDecimal.valueOf(
                                    ((double) fraud / total) * 100)
                            .setScale(2, RoundingMode.HALF_UP)
                            .doubleValue();

        }

        ReportDto dto = new ReportDto();

        dto.setTotalTransactions(total);
        dto.setSafeTransactions(safe);
        dto.setSuspiciousTransactions(suspicious);
        dto.setFraudTransactions(fraud);
        dto.setFraudPercentage(fraudPercentage);

        return dto;

    }

}