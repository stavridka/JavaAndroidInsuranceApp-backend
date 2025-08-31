package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.ImportCalculation;

import lombok.Getter;
import lombok.Setter;


import java.util.List;
import java.util.Map;
@Getter
@Setter
public class Person {

    private String dateOfBirth;
    private String lastName;
    private String name;
    private String middleName;
    private String email1;
    private String phone1;
    private Boolean isIndividualEntrepreneur;
    private String innNumber;
    private List<Map<String, Object>> addresses;


    public Person(String dateOfBirth, String lastName, String name, String email1, String middleName, String phone1, Boolean isIndividualEntrepreneur, String innNumber, List<Map<String, Object>> addresses) {
        this.dateOfBirth = dateOfBirth;
        this.lastName = lastName;
        this.name = name;
        this.email1 = email1;
        this.middleName = middleName;
        this.phone1 = phone1;
        this.isIndividualEntrepreneur = isIndividualEntrepreneur;
        this.innNumber = innNumber;
        this.addresses = addresses;
    }


}
