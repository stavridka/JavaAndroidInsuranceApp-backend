package ru.gubarev.spring.RestPolicyService.services;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.gubarev.spring.RestPolicyService.models.Consumer;
import ru.gubarev.spring.RestPolicyService.repositories.ConsumerRepo;

@Service
public class ConsumerService {

    private final ConsumerRepo consumerRepo;


    @Autowired
    public ConsumerService(ConsumerRepo consumerRepo) {
        this.consumerRepo = consumerRepo;
    }
    @Transactional
    public void save(Consumer consumer) {
        consumerRepo.save(consumer);
    }



}
