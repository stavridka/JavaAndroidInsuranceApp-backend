package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.ImportCalculation;

public class ImportRequest {

    private String version;
    private ImportModel model;


    public ImportRequest(String version, ImportModel model) {
        this.version = version;
        this.model = model;
    }


    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public ImportModel getModel() {
        return model;
    }

    public void setModel(ImportModel model) {
        this.model = model;
    }
}
