package ru.gubarev.spring.RestPolicyService.services;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import ru.gubarev.spring.RestPolicyService.models.Policy;
import ru.gubarev.spring.RestPolicyService.repositories.PolicyRepo;

import java.util.List;

@Service
public class PolicyService {

    private final PolicyRepo policyRepo;


    public PolicyService(PolicyRepo policyRepo) {
        this.policyRepo = policyRepo;
    }
    @Transactional
    public void save(Policy policy) {
        policyRepo.save(policy);
    }

    public Policy getByDealId(String dealId) {
        return policyRepo.getPolicyByDealId(dealId).orElse(null);
    }

    public List<Policy> getAllByUserIdAndStatus(int id, String status) {
        return policyRepo.getAllByUserIdAndStatus(id, status);
    }

}
