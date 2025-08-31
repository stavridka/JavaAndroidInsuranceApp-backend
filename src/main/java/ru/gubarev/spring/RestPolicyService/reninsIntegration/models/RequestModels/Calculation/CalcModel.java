package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Calculation;

import java.util.List;
import java.util.Map;

public class CalcModel {

    private CalcDeal deal;
    private List<Map<String, Object>> dealObjects;

    public CalcModel(CalcDeal deal, List<Map<String, Object>> dealObjects ){
        this.deal = deal;
        this.dealObjects = dealObjects;
    }

    public CalcDeal getDeal() {
        return deal;
    }

    public void setDeal(CalcDeal deal) {
        this.deal = deal;
    }

    public List<Map<String, Object>> getDealObjects() {
        return dealObjects;
    }

    public void setDealObjects(List<Map<String, Object>> dealObjects) {
        this.dealObjects = dealObjects;
    }
}
