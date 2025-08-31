package ru.gubarev.spring.RestPolicyService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.gubarev.spring.RestPolicyService.models.Auto;

import java.util.Optional;


@Repository
public interface AutoRepo extends JpaRepository<Auto, Integer> {

    Optional<Auto> findById(int id);

}
