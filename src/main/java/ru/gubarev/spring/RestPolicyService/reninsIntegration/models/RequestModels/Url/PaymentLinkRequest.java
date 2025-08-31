package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Url;


public class PaymentLinkRequest {



    private String policyId;
    private String successUrl;
    private String failUrl;



    public PaymentLinkRequest(String policyId, String successUrl, String failUrl) {
        this.policyId = policyId;
        this.successUrl = successUrl;
        this.failUrl = failUrl;
    }


    public String getPolicyId() {
        return policyId;
    }

    public void setPolicyId(String policyId) {
        this.policyId = policyId;
    }

    public String getSuccessUrl() {
        return successUrl;
    }

    public void setSuccessUrl(String successUrl) {
        this.successUrl = successUrl;
    }

    public String getFailUrl() {
        return failUrl;
    }

    public void setFailUrl(String failUrl) {
        this.failUrl = failUrl;
    }


}
