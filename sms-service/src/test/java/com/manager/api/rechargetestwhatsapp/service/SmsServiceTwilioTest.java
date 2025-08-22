package com.manager.api.rechargetestwhatsapp.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
class SmsServiceTwilioTest {

    @Autowired
    SmsServiceTwilio smsService;

    @BeforeEach
    void setUp() {
    }

    @Test
    void testSendPassword_PhoneNumberIsNotValid() {
        assertThatThrownBy(() -> smsService.sendPassword(""));
    }

    @Test
    void testSendPassword_PhoneNumberIsValid() {
        String response = smsService.sendPassword("+1234567890");
        assertThat(response).isNotBlank();
    }

}