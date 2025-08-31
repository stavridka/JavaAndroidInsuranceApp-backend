package ru.gubarev.spring.RestPolicyService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.gubarev.spring.RestPolicyService.models.Uuser;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<Uuser, Integer> {

    Optional<Uuser> findById(Integer id);

    Optional<Uuser> findByNickname(String username);

}
