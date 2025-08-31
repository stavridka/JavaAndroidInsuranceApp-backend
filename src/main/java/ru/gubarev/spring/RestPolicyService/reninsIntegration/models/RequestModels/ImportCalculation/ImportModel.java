package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.ImportCalculation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ImportModel {

    private ImportDeal deal;
    private List<Map<String, Object>> dealObjects;


    public ImportModel(ImportDeal deal, List<Map<String, Object>> dealObjects) {
        this.deal = deal;
        this.dealObjects = dealObjects;
    }


    public ImportDeal getDeal() {
        return deal;
    }

    public void setDeal(ImportDeal deal) {
        this.deal = deal;
    }

    public List<Map<String, Object>> getDealObjects() {
        return dealObjects;
    }

    public void setDealObjects(List<Map<String, Object>> dealObjects) {
        this.dealObjects = dealObjects;
    }
}
