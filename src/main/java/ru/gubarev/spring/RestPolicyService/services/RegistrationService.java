package ru.gubarev.spring.RestPolicyService.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.gubarev.spring.RestPolicyService.models.Uuser;
import ru.gubarev.spring.RestPolicyService.repositories.UserRepo;


@Service
public class RegistrationService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public RegistrationService(UserRepo peopleRepo, PasswordEncoder passwordEncoder) {

        this.userRepo = peopleRepo;
        this.passwordEncoder = passwordEncoder;

    }

    @Transactional
    public void register(Uuser uuser) {

        String encodedPassword = passwordEncoder.encode(uuser.getPassword());
        uuser.setPassword(encodedPassword);
        uuser.setRole("ROLE_USER");
        userRepo.save(uuser);

    }

}
