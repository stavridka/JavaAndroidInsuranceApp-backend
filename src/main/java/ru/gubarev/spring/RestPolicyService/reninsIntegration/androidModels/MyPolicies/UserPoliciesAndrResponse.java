package ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.MyPolicies;

import lombok.Getter;
import lombok.Setter;
import ru.gubarev.spring.RestPolicyService.dto.PolicyDTO;

import java.util.List;


@Getter
@Setter
public class UserPoliciesAndrResponse {

    List<PolicyDTO> policies;


    public UserPoliciesAndrResponse(List<PolicyDTO> policies) {
        this.policies = policies;
    }


}
