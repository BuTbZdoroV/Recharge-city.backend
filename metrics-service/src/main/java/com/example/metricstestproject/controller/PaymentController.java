package com.example.metricstestproject.controller;

import com.example.metricstestproject.service.PaymentMetricsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/metrics/payments/")
public class PaymentController {

    private final PaymentMetricsService paymentService;

    @GetMapping("/revenue/total")
    public ResponseEntity<?> getTotalRevenue() {
        return ResponseEntity.ok(paymentService.getTotalRevenue());
    }

    @GetMapping("/revenue/by-type")
    public ResponseEntity<?> getRevenueByType() {
        return ResponseEntity.ok(paymentService.getRevenueByType());
    }

    @GetMapping("/tariffs")
    public ResponseEntity<?> getTariffDistribution() {
        return ResponseEntity.ok(paymentService.getTariffDistribution());
    }

    @GetMapping("/arppu")
    public ResponseEntity<?> getARPPU() {
        return ResponseEntity.ok(paymentService.getARPPU());
    }

    @GetMapping("/ltv")
    public ResponseEntity<?> getLTV(@RequestParam Integer avgMonths) {
        return ResponseEntity.ok(paymentService.calculateLTV(avgMonths));
    }

    @GetMapping("/transactions")
    public ResponseEntity<?> getTransactionsStatus() {
        return ResponseEntity.ok(paymentService.getTransactionsStatus());
    }

}
