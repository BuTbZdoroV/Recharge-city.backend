package com.manager.api.rechargetestwhatsapp.service;

import com.manager.api.rechargetestwhatsapp.model.entity.SmsCodeInfo;
import com.manager.api.rechargetestwhatsapp.repository.SmsCodeRepository;
import com.manager.api.rechargetestwhatsapp.service.exception.RechargeApiException;
import com.manager.api.rechargetestwhatsapp.service.utils.PasswordUtils;
import com.manager.api.rechargetestwhatsapp.service.config.TwilioConfig;
import com.twilio.Twilio;
import com.twilio.exception.ApiException;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

import java.time.LocalDateTime;
import java.util.Objects;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class SmsServiceTwilio implements ISmsService {

    private final SmsCodeRepository smsRepository;
    private static final Integer INVALID_PHONE_NUMBER_EXCEPTION_CODE = 21211;
    private static final Integer INVALID_PHONE_NUMBER_UNSUPPORTED_COUNTRY = 21612;
    private static final String APPLE_TEST_PHONENUMBER = "+8618005028186";

    private final TwilioConfig twilioConfig;
    private final PasswordUtils passwordUtils;

    @Override
    public String sendPassword(String userPhoneNumber) {

        if (userPhoneNumber == null || userPhoneNumber.trim().isEmpty()) {
            throw new RechargeApiException(HttpStatus.BAD_REQUEST, "Phone number cannot be empty");
        }

        String fromPhone = twilioConfig.getTwilioPhoneNumber();
        if (userPhoneNumber.startsWith("+44")) {
            fromPhone = "Recharge";
        }
        String generatedPassword = passwordUtils.generateRandomPassword();

        // For testing Account at Apple Connect
        if (userPhoneNumber.equals(APPLE_TEST_PHONENUMBER)) {
            generatedPassword = "123456";
            SmsCodeInfo smsCodeInfo = SmsCodeInfo.builder()
                    .toUserPhone(userPhoneNumber)
                    .generatedPassword(generatedPassword)
                    .createdAt(LocalDateTime.now())
                    .build();

            smsRepository.save(smsCodeInfo);
            return "Password sent to " + userPhoneNumber;
        }

        try {
            Twilio.init(twilioConfig.getAccountSid(), twilioConfig.getAuthToken());
            Message.creator(
                            new PhoneNumber(userPhoneNumber),
                            new PhoneNumber(fromPhone),
                            "Your generated password is: " + generatedPassword)
                    .create();

        } catch (ApiException e) {
            if (Objects.equals(e.getCode(), INVALID_PHONE_NUMBER_EXCEPTION_CODE)) {
                throw new RechargeApiException(HttpStatus.BAD_REQUEST, INVALID_PHONE_NUMBER_EXCEPTION_CODE,
                        "Unable to send SMS due to an invalid phone number");
            } else if (Objects.equals(e.getCode(), INVALID_PHONE_NUMBER_UNSUPPORTED_COUNTRY)) {
                throw new RechargeApiException(HttpStatus.BAD_REQUEST, INVALID_PHONE_NUMBER_UNSUPPORTED_COUNTRY,
                        "Sorry, the phone numbers of this country are not supported yet, please try another one.");
            } else {
                throw new RechargeApiException(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong, check your phone number or try again later");
            }
        } catch (Exception e) {
            throw new RechargeApiException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }

        SmsCodeInfo smsCodeInfo = SmsCodeInfo.builder()
                .toUserPhone(userPhoneNumber)
                .generatedPassword(generatedPassword)
                .createdAt(LocalDateTime.now())
                .build();

        smsRepository.save(smsCodeInfo);
        return "Password sent to " + userPhoneNumber;
    }
}

