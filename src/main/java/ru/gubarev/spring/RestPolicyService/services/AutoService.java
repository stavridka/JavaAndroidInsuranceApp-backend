package ru.gubarev.spring.RestPolicyService.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gubarev.spring.RestPolicyService.models.Auto;
import ru.gubarev.spring.RestPolicyService.repositories.AutoRepo;

@Service
public class AutoService {

    private final AutoRepo autoRepo;

    @Autowired
    public AutoService(AutoRepo autoRepo) {
        this.autoRepo = autoRepo;
    }

    @Transactional
    public void save(Auto auto) {
        autoRepo.save(auto);
    }

    public Auto getById(int id) {
        return autoRepo.findById(id).orElse(null);
    }

}
