package com.example.metricstestproject.service.utils;

import org.springframework.stereotype.Component;

@Component
public class MetricsUtils {

    public Double calculateConversionRates(Long startCount, Long endCount) {
        if (startCount == 0) return 0.0;
        return (endCount * 100.0) / startCount;
    }

}
