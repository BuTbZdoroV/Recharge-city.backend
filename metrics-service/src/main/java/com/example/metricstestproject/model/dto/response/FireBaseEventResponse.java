package com.example.metricstestproject.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FireBaseEventResponse {

    private String id;
    private String userId;
    private String eventName;
    private LocalDateTime timestamp;
    private String device;
    private String country;

}
