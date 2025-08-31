package ru.gubarev.spring.RestPolicyService.controllers;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import ru.gubarev.spring.RestPolicyService.dto.AuthenticationDTO;
import ru.gubarev.spring.RestPolicyService.dto.UuserDTO;
import ru.gubarev.spring.RestPolicyService.models.Uuser;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Authorization.JWTResponse;
import ru.gubarev.spring.RestPolicyService.security.JWTUtil;
import ru.gubarev.spring.RestPolicyService.services.RegistrationService;
import ru.gubarev.spring.RestPolicyService.services.UuserService;
import ru.gubarev.spring.RestPolicyService.utils.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final DtoConverter dtoConverter;
    private final RegistrationService registrationService;
    private final UuserService uuserService;
    private final JWTUtil jWTUtil;
    private final UuserValidator uuserValidator;
    private final AuthenticationProvider authenticationProvider;

    @Autowired
    public AuthController(DtoConverter dtoConverter, RegistrationService registrationService, UuserService uuserService, JWTUtil jWTUtil, UuserValidator uuserValidator, AuthenticationProvider authenticationProvider) {
        this.dtoConverter = dtoConverter;
        this.registrationService = registrationService;
        this.uuserService = uuserService;
        this.jWTUtil = jWTUtil;
        this.uuserValidator = uuserValidator;
        this.authenticationProvider = authenticationProvider;
    }


    @PostMapping("/registration")
    public Map<String, String> registration(@RequestBody @Valid UuserDTO uuserDto, BindingResult bindingResult) {

        Uuser u = dtoConverter.convertToUuser(uuserDto);

        uuserValidator.validate(u, bindingResult);

        Map<String,String > map = new HashMap<>();
        if (bindingResult.hasErrors()) {

            List<FieldError> fieldErrors = bindingResult.getFieldErrors();
            map.put("status", "400");
            for (FieldError f: fieldErrors) {
                map.put(f.getField(), f.getDefaultMessage());

            }
            return map;

        }else{
            registrationService.register(u);

            String token = jWTUtil.generateToken(u);
            map.put("status", "200");
            map.put("token", token);
            return map;
        }



    }

    @PostMapping("/login")
    public JWTResponse login(@RequestBody AuthenticationDTO authenticationDTO) {

        try {
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(authenticationDTO.getNickname(),
                            authenticationDTO.getPassword());
            authenticationProvider.authenticate(authenticationToken);
        } catch (BadCredentialsException e){
            throw new BadCredentialsException("Неверный логин или пароль");
        }

        Uuser u = uuserService.getByUsername(authenticationDTO.getNickname());
        String token = jWTUtil.generateToken(u);
        return new JWTResponse(true, token);

    }


    @ExceptionHandler(InvalidRegistrationParameters.class)
    public ResponseEntity<RegistrationErrorResponse> unsuccessfulRegistration(InvalidRegistrationParameters e) {
        RegistrationErrorResponse res = new RegistrationErrorResponse(
                e.getParameters(),
                System.currentTimeMillis());
        return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<LoginErrorResponse> unsuccessfulLogin(BadCredentialsException e) {
        LoginErrorResponse res = new LoginErrorResponse(
                e.getMessage(),
                System.currentTimeMillis());
        return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
    }


}
