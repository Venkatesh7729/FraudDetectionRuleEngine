package com.fraud.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fraud.dto.FraudRuleDto;
import com.fraud.entity.AuditLog;
import com.fraud.entity.FraudRule;
import com.fraud.exception.ResourceNotFoundException;
import com.fraud.mapper.FraudMapper;
import com.fraud.repository.AuditLogRepository;
import com.fraud.repository.FraudRuleRepository;
import com.fraud.util.MapperUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class FraudRuleServiceImpl implements FraudRuleService {

    private final FraudRuleRepository fraudRuleRepository;

    private final AuditLogRepository auditLogRepository;

    private final FraudMapper fraudMapper;

    @Override
    public FraudRuleDto createRule(FraudRuleDto ruleDto) {

        FraudRule rule = fraudMapper.toEntity(ruleDto);

        rule = fraudRuleRepository.save(rule);

        saveAuditLog(
                "CREATE_RULE",
                rule.getId(),
                "Fraud rule created : " + rule.getRuleName());

        return fraudMapper.toDto(rule);

    }

    @Override
    public FraudRuleDto updateRule(
            Long id,
            FraudRuleDto ruleDto) {

        FraudRule rule = fraudRuleRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Fraud Rule not found."));

        MapperUtil.updateRule(rule, ruleDto);

        rule = fraudRuleRepository.save(rule);

        saveAuditLog(
                "UPDATE_RULE",
                rule.getId(),
                "Fraud rule updated : " + rule.getRuleName());

        return fraudMapper.toDto(rule);

    }

    @Override
    public void deleteRule(Long id) {

        FraudRule rule = fraudRuleRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Fraud Rule not found."));

        fraudRuleRepository.delete(rule);

        saveAuditLog(
                "DELETE_RULE",
                id,
                "Fraud rule deleted : " + rule.getRuleName());

    }

    @Override
    @Transactional(readOnly = true)
    public FraudRuleDto getRule(Long id) {

        FraudRule rule = fraudRuleRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Fraud Rule not found."));

        return fraudMapper.toDto(rule);

    }

    @Override
    @Transactional(readOnly = true)
    public List<FraudRuleDto> getAllRules() {

        return fraudRuleRepository
                .findAll()
                .stream()
                .map(fraudMapper::toDto)
                .collect(Collectors.toList());

    }

    @Override
    @Transactional(readOnly = true)
    public List<FraudRule> getActiveRules() {

        return fraudRuleRepository
                .findByEnabledTrueOrderByPriorityAsc();

    }

    /**
     * Save Audit Log
     */
    private void saveAuditLog(
            String action,
            Long entityId,
            String message) {

        AuditLog audit = AuditLog.builder()
                .action(action)
                .entity("FRAUD_RULE")
                .entityId(entityId)
                .message(message)
                .createdAt(LocalDateTime.now())
                .build();

        auditLogRepository.save(audit);

    }

}