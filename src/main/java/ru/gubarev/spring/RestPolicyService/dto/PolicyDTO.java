package ru.gubarev.spring.RestPolicyService.dto;


import lombok.Getter;
import lombok.Setter;
import ru.gubarev.spring.RestPolicyService.models.Auto;
import ru.gubarev.spring.RestPolicyService.models.Consumer;


@Getter
@Setter
public class PolicyDTO {

    private String dealId;

    private Double premium;

    private String status;

    private Auto auto;

    private Consumer consumer;

    public PolicyDTO() {
    }

    public PolicyDTO(String dealId, Double premium, String status, Auto auto, Consumer consumer) {
        this.dealId = dealId;
        this.premium = premium;
        this.status = status;
        this.auto = auto;
        this.consumer = consumer;
    }
}
