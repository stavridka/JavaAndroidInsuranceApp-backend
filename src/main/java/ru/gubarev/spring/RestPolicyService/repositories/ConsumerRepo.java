package ru.gubarev.spring.RestPolicyService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.gubarev.spring.RestPolicyService.models.Consumer;

@Repository
public interface ConsumerRepo extends JpaRepository<Consumer, Integer> {

}
