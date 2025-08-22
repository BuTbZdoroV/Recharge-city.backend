package com.example.metricstestproject.model.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "payments")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentEvent {
    @Id
    private String id;
    private String userId;
    private BigDecimal amount;
    private PaymentType type;
    private TariffPlan tariff;
    private PaymentStatus status;
    private LocalDateTime createdAt;
    
    public enum PaymentType { FIRST, RECURRING, PREMIUM }
    public enum TariffPlan { BASIC, PLUS, PREMIUM }
    public enum PaymentStatus { SUCCESS, FAILED }
}