package ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Url;



public class PaymentLinkAndrResponse {

    private String paymentLink;


    public PaymentLinkAndrResponse(String paymentLink) {
        this.paymentLink = paymentLink;
    }

    public String getPaymentLink() {
        return paymentLink;
    }

    public void setPaymentLink(String paymentLink) {
        this.paymentLink = paymentLink;
    }
}
