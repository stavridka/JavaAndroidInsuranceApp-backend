package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Calculation;

import com.fasterxml.jackson.annotation.JsonProperty;


public class CalcResponse {

    @JsonProperty("model")
    private Model model;

    @JsonProperty("isSuccess")
    private boolean isSuccess;


    public Model getModel() {
        return model;
    }

    public void setModel(Model model) {
        this.model = model;
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public void setSuccess(boolean success) {
        isSuccess = success;
    }
}
