package com.example.metricstestproject.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FireBaseEventRequest {

    private String userId;
    private String eventName;
    private LocalDateTime timestamp;
    private String device;
    private String country;

}
