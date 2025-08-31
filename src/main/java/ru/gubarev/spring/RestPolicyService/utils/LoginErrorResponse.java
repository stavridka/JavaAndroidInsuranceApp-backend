package ru.gubarev.spring.RestPolicyService.utils;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginErrorResponse {

    private String error;
    private long timestamp;

    public LoginErrorResponse() {
    }


    public LoginErrorResponse(String error, long timestamp) {
        this.error = error;
        this.timestamp = timestamp;
    }
}
