package ru.gubarev.spring.RestPolicyService.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.gubarev.spring.RestPolicyService.models.Uuser;
import ru.gubarev.spring.RestPolicyService.repositories.UserRepo;

import java.util.Optional;


@Service
public class UuserService {

    private final UserRepo userRepo;

    @Autowired
    public UuserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public Uuser getByUsername(String username) {
        Optional<Uuser> u = userRepo.findByNickname(username);
        return u.orElse(null);

    }

}
