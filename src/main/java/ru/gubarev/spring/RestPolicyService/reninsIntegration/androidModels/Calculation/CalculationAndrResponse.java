package ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Calculation;


public class CalculationAndrResponse {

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
