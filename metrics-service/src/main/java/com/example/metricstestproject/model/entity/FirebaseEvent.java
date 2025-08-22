package com.example.metricstestproject.model.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "firebase_events")
public class FirebaseEvent {
    @Id
    private String id;
    private String userId;
    private String eventName;
    private LocalDateTime timestamp;
    private String device;
    private String country;
}