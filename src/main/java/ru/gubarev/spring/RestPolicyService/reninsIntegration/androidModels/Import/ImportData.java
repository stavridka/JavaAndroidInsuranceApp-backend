package ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Import;


import ru.gubarev.spring.RestPolicyService.dto.ConsumerDTO;

public class ImportData {

    private String dealId;
    private ConsumerDTO consumer;

    public ImportData() {
    }

    public String getDealId() {
        return dealId;
    }

    public void setDealId(String dealId) {
        this.dealId = dealId;
    }

    public ConsumerDTO getConsumer() {
        return consumer;
    }

    public void setConsumer(ConsumerDTO consumer) {
        this.consumer = consumer;
    }
}
