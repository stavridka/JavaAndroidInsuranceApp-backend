package ru.gubarev.spring.RestPolicyService.dto;


import lombok.Getter;
import lombok.Setter;
import ru.gubarev.spring.RestPolicyService.models.Auto;

@Getter
@Setter
public class CalculationDTO {


    private String dealId;

    private double premium;

    private Auto auto;


    public CalculationDTO() {}
}
