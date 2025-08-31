package ru.gubarev.spring.RestPolicyService.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.gubarev.spring.RestPolicyService.models.Uuser;
import ru.gubarev.spring.RestPolicyService.repositories.UserRepo;
import ru.gubarev.spring.RestPolicyService.security.UuserDetails;

import java.util.Optional;

@Service
public class UuserDetailsService implements UserDetailsService {


    private final UserRepo userRepo;

    @Autowired
    public UuserDetailsService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Optional<Uuser> uuser = userRepo.findByNickname(username);
        if (uuser.isEmpty()) {
            throw new UsernameNotFoundException("User not found!");
        }
        return new UuserDetails(uuser.get());

    }
}
