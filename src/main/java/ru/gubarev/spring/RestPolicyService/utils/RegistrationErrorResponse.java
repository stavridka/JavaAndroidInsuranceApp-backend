package ru.gubarev.spring.RestPolicyService.utils;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class RegistrationErrorResponse {

    private Map<String, Object> errorMap;

    private long timestamp;

    public RegistrationErrorResponse() {
    }

    public RegistrationErrorResponse(Map<String, Object> errorMap, long timestamp) {
        this.errorMap = errorMap;
        this.timestamp = timestamp;
    }
}
