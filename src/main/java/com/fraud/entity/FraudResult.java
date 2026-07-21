package com.fraud.entity;

import java.time.LocalDateTime;

import com.fraud.enums.FraudCategory;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fraud_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FraudResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_id", nullable = false, unique = true)
    private Transaction transaction;

    @Enumerated(EnumType.STRING)
    private FraudCategory fraudCategory;

    private String reasonCode;

    private Integer score;

    private String ruleTriggered;

    private LocalDateTime processedTime;

}