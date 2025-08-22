package com.example.metricstestproject.service;

import com.example.metricstestproject.model.dto.request.FireBaseEventRequest;
import com.example.metricstestproject.model.dto.response.FireBaseEventResponse;
import com.example.metricstestproject.model.entity.FirebaseEvent;
import com.example.metricstestproject.repository.FireBaseEventRepository;
import com.example.metricstestproject.service.utils.MetricsUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FireBaseService {
    private final FireBaseEventRepository firebaseEventRepository;
    private final MetricsUtils metricsUtils;

    public Map<String, Double> getConversionRates() {
        return Map.of(
                "first_open_to_subscription", calculateCR("first_open", "subscription_activated"),
                "login_code_activated", calculateCR("login_code_sent", "login_code_activated"),
                "payment_method_added", calculateCR("login_add_payment_method_opened", "payment_method_added")
        );
    }

    private double calculateCR(String startEvent, String endEvent) {
        long startCount = firebaseEventRepository.countByEventName(startEvent);
        long endCount = firebaseEventRepository.countByEventName(endEvent);
        return metricsUtils.calculateConversionRates(startCount, endCount);
    }

    public Map<String, Object> getUserBehaviorMetrics() {
        return Map.of(
                "session_start", firebaseEventRepository.countByEventName("session_start"),
                "app_foreground", firebaseEventRepository.countByEventName("app_foreground"),
                "first_open", firebaseEventRepository.countByEventName("first_open"),
                "qr_scanned", firebaseEventRepository.countByEventName("qr_scanned"),
                "powerbank_rented", firebaseEventRepository.countByEventName("powerbank_rented")
        );
    }

    public Map<String, Object> getSubscriptionMetrics() {
        return Map.of(
                "subscription_activated", firebaseEventRepository.countByEventName("subscription_activated"),
                "subscription_canceled", firebaseEventRepository.countByEventName("subscription_canceled"),
                "subscription_failed", firebaseEventRepository.countByEventName("subscription_failed"),
                "payments_card_added", firebaseEventRepository.countByEventName("payments_card_added"),
                "apple_pay_added", firebaseEventRepository.countByEventName("apple_pay_added"),
                "payments_failed", firebaseEventRepository.countByEventName("payments_failed")
        );
    }

    public Map<String, Double> getRetentionRates() {
        return Map.of(
                "D1", calculateRetention(1),
                "D3", calculateRetention(3),
                "D7", calculateRetention(7),
                "D30", calculateRetention(30)
        );
    }

    private double calculateRetention(int days) {
        LocalDate today = LocalDate.now();
        List<String> day0Users = firebaseEventRepository.findDistinctUsersByDate(today);
        List<String> dayNUsers = firebaseEventRepository.findDistinctUsersByDate(today.minusDays(days));

        dayNUsers.retainAll(day0Users);
        return day0Users.isEmpty() ? 0 : (dayNUsers.size() * 100.0) / day0Users.size();
    }

    public Map<String, Object> getDeviceAndRegionMetrics() {
        return Map.of(
                "devices", Map.of(
                        "iOS", firebaseEventRepository.countByDevice("iOS"),
                        "Android", firebaseEventRepository.countByDevice("Android")
                ),
                "regions", firebaseEventRepository.countUsersByCountry()
                        .stream()
                        .collect(Collectors.toMap(
                                FireBaseEventRepository.CountryCount::getCountry,
                                FireBaseEventRepository.CountryCount::getUsersCount
                        ))
        );
    }

    public long getSupportRequestsCount() {
        return firebaseEventRepository.countByEventName("write_to_support");
    }

    public ResponseEntity<?> addFireBaseEvent(FireBaseEventRequest request) {
        if (request == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST);

        FirebaseEvent firebaseEvent = FirebaseEvent.builder()
                .eventName(request.getEventName())
                .country(request.getCountry())
                .device(request.getDevice())
                .userId(request.getUserId())
                .timestamp(LocalDateTime.now())
                .build();

        FirebaseEvent savedEvent = firebaseEventRepository.save(firebaseEvent);
        FireBaseEventResponse firebaseEventResponse = FireBaseEventResponse.builder()
                .id(savedEvent.getId())
                .eventName(savedEvent.getEventName())
                .country(savedEvent.getCountry())
                .device(savedEvent.getDevice())
                .userId(savedEvent.getUserId())
                .timestamp(savedEvent.getTimestamp())
                .build();

        return ResponseEntity.ok().body(firebaseEventResponse);
    }
}