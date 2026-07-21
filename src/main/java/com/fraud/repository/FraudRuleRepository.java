package com.fraud.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fraud.entity.FraudRule;

public interface FraudRuleRepository extends JpaRepository<FraudRule, Long> {

    List<FraudRule> findByEnabledTrueOrderByPriorityAsc();

}