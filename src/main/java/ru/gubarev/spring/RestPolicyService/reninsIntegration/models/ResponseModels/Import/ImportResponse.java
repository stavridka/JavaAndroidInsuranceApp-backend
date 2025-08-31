package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Import;

public class ImportResponse {

    private Model model;
    private boolean isSuccess;


    public Model getModel() {
        return model;
    }

    public void setModel(Model model) {
        this.model = model;
    }

    public boolean isSuccess() {
        return isSuccess;
    }

    public void setSuccess(boolean success) {
        isSuccess = success;
    }
}
