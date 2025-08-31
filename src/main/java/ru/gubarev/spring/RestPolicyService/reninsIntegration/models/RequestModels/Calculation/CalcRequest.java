package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Calculation;

public class CalcRequest {

    private int version;
    private CalcModel model;


    public CalcRequest(int version, CalcModel model){
        this.version = version;
        this.model = model;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public CalcModel getModel() {
        return model;
    }

    public void setModel(CalcModel model) {
        this.model = model;
    }
}
