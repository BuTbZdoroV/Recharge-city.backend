package com.example.metricstestproject.service;

import com.example.metricstestproject.model.entity.PaymentEvent;
import com.example.metricstestproject.repository.PaymentEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentMetricsService {

    private final PaymentEventRepository paymentEventRepository;

    public Double getTotalRevenue() {
        return paymentEventRepository.getTotalRevenue();
    }

    public Map<PaymentEvent.PaymentType, Double> getRevenueByType() {
        return paymentEventRepository.getRevenueByType().stream()
                .collect(Collectors.toMap(
                        PaymentEventRepository.RevenueByType::getType,
                        PaymentEventRepository.RevenueByType::getTotal
                ));
    }

    public Map<PaymentEvent.TariffPlan, Long> getTariffDistribution() {
        return paymentEventRepository.getTariffDistribution().stream()
                .collect(Collectors.toMap(
                        PaymentEventRepository.TariffDistribution::getTariff,
                        PaymentEventRepository.TariffDistribution::getCount
                ));
    }

    public Double getARPPU() {
        return paymentEventRepository.getARPPU();
    }

    public Double calculateLTV(int avgSubscriptionMonths) {
        return getARPPU() + avgSubscriptionMonths;
    }

    public Map<PaymentEvent.PaymentStatus, Long> getTransactionsStatus() {
        return Map.of(
                PaymentEvent.PaymentStatus.SUCCESS, paymentEventRepository.countByStatus(PaymentEvent.PaymentStatus.SUCCESS),
                PaymentEvent.PaymentStatus.FAILED, paymentEventRepository.countByStatus(PaymentEvent.PaymentStatus.FAILED)
        );
    }

}
