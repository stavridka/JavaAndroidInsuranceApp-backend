package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.ImportCalculation;



public class Insurant {

    private String dealObjects;


    public Insurant(String dealObjects) {
        this.dealObjects = dealObjects;
    }

    public String getDealObjects() {
        return dealObjects;
    }

    public void setDealObjects(String dealObjects) {
        this.dealObjects = dealObjects;
    }
}
