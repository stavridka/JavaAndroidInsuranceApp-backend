package ru.gubarev.spring.RestPolicyService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.gubarev.spring.RestPolicyService.models.Calculation;

import java.util.List;
import java.util.Optional;


@Repository
public interface CalculationRepo extends JpaRepository<Calculation, Integer> {

    Optional<Calculation> getCalculationByDealId(String dealId);
    List<Calculation> findAllByUserId(int id);
    void deleteCalculationByDealId(String dealId);
}

