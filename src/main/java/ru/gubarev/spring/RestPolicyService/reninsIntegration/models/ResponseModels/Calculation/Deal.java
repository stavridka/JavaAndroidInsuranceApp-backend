package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Calculation;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Deal {

    @JsonProperty("premium")
    private Double premium;

    @JsonProperty("dealType")
    private String dealType;

    @JsonProperty("dealId")
    private String dealId;



    public Double getPremium() {
        return premium;
    }

    public void setPremium(Double premium) {
        this.premium = premium;
    }

    public String getDealType() {
        return dealType;
    }

    public void setDealType(String dealType) {
        this.dealType = dealType;
    }

    public String getDealId() {
        return dealId;
    }

    public void setDealId(String dealId) {
        this.dealId = dealId;
    }
}
