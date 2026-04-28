package com.payflow.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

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

    @Column(unique = true)
    private String transactionId;

    private Long merchantId;

    private Double amount;

    private String currency;


    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    private String cardLast4;

    @Column(unique = true)
    private String idempotencyKey;

    private LocalDateTime createdAt;


}