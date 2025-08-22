package com.example.metricstestproject.controller;

import com.example.metricstestproject.model.dto.request.FireBaseEventRequest;
import com.example.metricstestproject.service.FireBaseService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/metrics/firebase/")
public class FireBaseController {

    private final FireBaseService fireBaseService;

    @Operation(description = "Calculates conversion rates between key user journey steps (e.g., first_open to subscription_activated)")
    @GetMapping("/conversions")
    public ResponseEntity<?> getConversionRates() {
        return ResponseEntity.ok(fireBaseService.getConversionRates());
    }

    @Operation(description = "Returns statistics about user actions like sessions, QR scans, and powerbank rentals")
    @GetMapping("/behavior")
    public ResponseEntity<?> getUserBehavior() {
        return ResponseEntity.ok(fireBaseService.getUserBehaviorMetrics());
    }

    @Operation(description = "Provides data about subscription activations, cancellations, and payment method additions")
    @GetMapping("/subscriptions")
    public ResponseEntity<?> getSubscriptionMetrics() {
        return ResponseEntity.ok(fireBaseService.getSubscriptionMetrics());
    }

    @Operation(description = "Calculates user retention metrics for D1, D3, D7 and D30 time periods")
    @GetMapping("/retention")
    public ResponseEntity<?> getRetentionRates() {
        return ResponseEntity.ok(fireBaseService.getRetentionRates());
    }

    @Operation(description = "Returns user distribution by devices (iOS/Android) and countries/regions")
    @GetMapping("/demographics")
    public ResponseEntity<?> getDemographics() {
        return ResponseEntity.ok(fireBaseService.getDeviceAndRegionMetrics());
    }

    @Operation(description = "Returns total number of customer support interactions")
    @GetMapping("/support")
    public ResponseEntity<?> getSupportRequestsCount() {
        return ResponseEntity.ok(fireBaseService.getSupportRequestsCount());
    }

    @PostMapping("/addEvent")
    public ResponseEntity<?> addEvent(
            @RequestBody FireBaseEventRequest request
    ) {
        return fireBaseService.addFireBaseEvent(request);
    }

}
