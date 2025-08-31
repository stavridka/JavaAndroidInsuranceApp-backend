package ru.gubarev.spring.RestPolicyService.services;


import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.gubarev.spring.RestPolicyService.models.Calculation;
import ru.gubarev.spring.RestPolicyService.repositories.CalculationRepo;

import java.util.List;

@Service
public class CalculationService {

    private final CalculationRepo calculationRepo;

    @Autowired
    public CalculationService(CalculationRepo calculationRepo) {
        this.calculationRepo = calculationRepo;
    }

    @Transactional
    public void save(Calculation calculation) {
        calculationRepo.save(calculation);
    }

    public Calculation getByDealId(String dealId) {
        return calculationRepo.getCalculationByDealId(dealId).orElse(null);
    }

    public List<Calculation> getAllByUserId(int id) {
        return calculationRepo.findAllByUserId(id);
    }

    @Transactional
    public void deleteByDealId(String dealId) {
        calculationRepo.deleteCalculationByDealId(dealId);
    }


}
