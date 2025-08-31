package ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Authorization;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JWTResponse {

    private boolean isSuccess;
    private String token;

    public JWTResponse() {
    }

    public JWTResponse(boolean isSuccess, String token) {
        this.isSuccess = isSuccess;
        this.token = token;
    }
}
