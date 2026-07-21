package com.fraud.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fraud.enums.TransactionStatus;
import com.fraud.enums.TransactionType;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String transactionId;

    @Column(nullable = false)
    private Long customerId;

    private Long merchantId;

    @Column(nullable = false)
    private BigDecimal amount;

    private String currency;

    private String country;

    private String city;

    private String ipAddress;

    private String deviceId;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    
    @Column(name = "idempotency_key", unique = true, length = 64)
    private String idempotencyKey;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    private LocalDateTime createdAt;

}