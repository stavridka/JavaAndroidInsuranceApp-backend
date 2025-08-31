package ru.gubarev.spring.RestPolicyService.utils;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;


@Getter
@Setter
public class InvalidRegistrationParameters extends RuntimeException {

    private Map<String, Object> parameters;

    public InvalidRegistrationParameters(Map<String, Object> message) {
        super();
        this.parameters = message;
    }
}
