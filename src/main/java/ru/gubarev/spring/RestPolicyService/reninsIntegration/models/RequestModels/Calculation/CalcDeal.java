package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Calculation;

import java.util.List;
import java.util.Map;

public class CalcDeal {

    private int id;
    private String dealType;
    private String dateStart;
    private List<Map<String, Integer>> auto;


    public CalcDeal(int id, String dealType, String dateStart, List<Map<String, Integer>> auto) {
        this.id = id;
        this.dealType = dealType;
        this.dateStart = dateStart;
        this.auto = auto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDealType() {
        return dealType;
    }

    public void setDealType(String dealType) {
        this.dealType = dealType;
    }

    public String getDateStart() {
        return dateStart;
    }

    public void setDateStart(String dateStart) {
        this.dateStart = dateStart;
    }

    public List<Map<String, Integer>> getAuto() {
        return auto;
    }

    public void setAuto(List<Map<String, Integer>> auto) {
        this.auto = auto;
    }
}
