package ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Calculation;

import ru.gubarev.spring.RestPolicyService.dto.AutoDTO;

public class CalculationData {

    private AutoDTO auto;

    public CalculationData() {
    }

    public AutoDTO getAuto() {
        return auto;
    }

    public void setAuto(AutoDTO auto) {
        this.auto = auto;
    }
}
