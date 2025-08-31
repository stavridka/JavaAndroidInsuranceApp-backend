package ru.gubarev.spring.RestPolicyService.utils;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import ru.gubarev.spring.RestPolicyService.models.Uuser;
import ru.gubarev.spring.RestPolicyService.repositories.UserRepo;
import ru.gubarev.spring.RestPolicyService.services.UuserDetailsService;

import java.util.Optional;

@Component
public class UuserValidator implements Validator {

    private final UuserDetailsService userDetailsService;
    private final UserRepo userRepo;

    @Autowired
    public UuserValidator(UuserDetailsService userDetailsService, UserRepo userRepo) {
        this.userDetailsService = userDetailsService;
        this.userRepo = userRepo;
    }


    @Override
    public boolean supports(Class<?> clazz) {
        return Uuser.class.equals(clazz);
    }

    @Override
    public void validate(Object o, Errors errors) {

        Uuser user = (Uuser) o;

        Optional<Uuser> us = userRepo.findByNickname(user.getNickname());
        if (us.isPresent()) {
            errors.rejectValue("nickname", null, "Пользователь с таким никнеймом уже существует");
        }



    }
}
