package com.manager.api.rechargetestwhatsapp.controller;

import com.manager.api.rechargetestwhatsapp.service.ISmsService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth/sms-controller")
public class SmsController {

    private final ISmsService serviceSenderSms;

    @PostMapping("/send-sms/{userphone}")
    public ResponseEntity<String> sendSms(@PathVariable String userphone) {
        return ResponseEntity.ok(serviceSenderSms.sendPassword(userphone));
    }
}