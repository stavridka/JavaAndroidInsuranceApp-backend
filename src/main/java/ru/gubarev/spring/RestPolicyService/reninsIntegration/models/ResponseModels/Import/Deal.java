package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Import;

public class Deal {

    private double premium;
    private String dealId;


    public double getPremium() {
        return premium;
    }

    public void setPremium(double premium) {
        this.premium = premium;
    }

    public String getDealId() {
        return dealId;
    }

    public void setDealId(String dealId) {
        this.dealId = dealId;
    }
}
