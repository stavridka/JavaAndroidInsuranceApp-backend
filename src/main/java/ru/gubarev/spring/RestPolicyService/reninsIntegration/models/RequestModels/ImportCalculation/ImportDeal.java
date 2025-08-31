package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.ImportCalculation;

public class ImportDeal {

    private String id;
    private String dealType;
    private String dateStart;
    private String calculationId;
    private Insurant insurant;


    public ImportDeal(String id, String dealType, String dateStart, String calculationId, Insurant insurant) {
        this.id = id;
        this.dealType = dealType;
        this.dateStart = dateStart;
        this.calculationId = calculationId;
        this.insurant = insurant;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public String getCalculationId() {
        return calculationId;
    }

    public void setCalculationId(String calculationId) {
        this.calculationId = calculationId;
    }

    public Insurant getInsurant() {
        return insurant;
    }

    public void setInsurant(Insurant insurant) {
        this.insurant = insurant;
    }
}
