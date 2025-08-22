package com.manager.api.rechargetestwhatsapp.service.utils;

import java.security.SecureRandom;

import org.springframework.stereotype.Component;

@Component
public class PasswordUtils {

    public String generateRandomPassword() {
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            int num = random.nextInt(10);
            sb.append(num);
        }
        return sb.toString();
    }
}