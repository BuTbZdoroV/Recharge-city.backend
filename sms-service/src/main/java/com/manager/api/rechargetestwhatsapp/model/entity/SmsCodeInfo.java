package com.manager.api.rechargetestwhatsapp.model.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "sms_codes")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SmsCodeInfo {

    @Id
    private String id;
    private String toUserPhone;
    private String generatedPassword;
    private LocalDateTime createdAt;

}
