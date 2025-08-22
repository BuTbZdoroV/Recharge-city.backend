package com.manager.api.rechargetestwhatsapp.service.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;


@Getter
public class RechargeApiException extends ResponseStatusException {
    private final int errorCode;

    public RechargeApiException(HttpStatusCode status, String reason) {
        super(status, reason);
        this.errorCode = status.value();
    }

    public RechargeApiException(HttpStatus status, int errorCode, String reason) {
        super(status, reason);
        this.errorCode = errorCode;
    }

}
