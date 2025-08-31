package ru.gubarev.spring.RestPolicyService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.gubarev.spring.RestPolicyService.models.Policy;

import java.util.List;
import java.util.Optional;

@Repository
public interface PolicyRepo extends JpaRepository<Policy, Integer> {

    Optional<Policy> getPolicyByDealId(String dealId);

    List<Policy> getAllByUserIdAndStatus(int id, String status);

}
