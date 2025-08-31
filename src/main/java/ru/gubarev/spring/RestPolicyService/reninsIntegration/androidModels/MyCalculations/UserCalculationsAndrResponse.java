package ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.MyCalculations;

import lombok.Getter;
import lombok.Setter;
import ru.gubarev.spring.RestPolicyService.dto.CalculationDTO;
import ru.gubarev.spring.RestPolicyService.models.Calculation;

import java.util.List;

@Getter
@Setter
public class UserCalculationsAndrResponse {

    private List<CalculationDTO> calculations;


    public UserCalculationsAndrResponse(List<CalculationDTO> calculations) {
        this.calculations = calculations;
    }
}
