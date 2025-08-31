package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Url;


public class PaymentLinkResponse {

    private String paymentUrl;
    private String isSuccess;


    public String getPaymentUrl() {
        return paymentUrl;
    }

    public void setPaymentUrl(String paymentUrl) {
        this.paymentUrl = paymentUrl;
    }

    public String getIsSuccess() {
        return isSuccess;
    }

    public void setIsSuccess(String isSuccess) {
        this.isSuccess = isSuccess;
    }


}
