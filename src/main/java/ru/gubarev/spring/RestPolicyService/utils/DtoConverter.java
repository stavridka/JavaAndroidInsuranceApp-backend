package ru.gubarev.spring.RestPolicyService.utils;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.gubarev.spring.RestPolicyService.dto.*;
import ru.gubarev.spring.RestPolicyService.models.*;

@Component
public class DtoConverter {

    private final ModelMapper modelMapper;

    @Autowired
    public DtoConverter(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Uuser convertToUuser(UuserDTO uuserDTO) {
        return modelMapper.map(uuserDTO, Uuser.class);
    }

    public Auto convertToAuto(AutoDTO autoDTO) {
        return modelMapper.map(autoDTO, Auto.class);
    }

    public Consumer convertToConsumer(ConsumerDTO consumerDTO) {
        return modelMapper.map(consumerDTO, Consumer.class);
    }

    public CalculationDTO convertToCalculationDTO(Calculation calculation) {
        return modelMapper.map(calculation, CalculationDTO.class);
    }

    public PolicyDTO convertToPolicyDTO(Policy policy) {
        return modelMapper.map(policy, PolicyDTO.class);
    }

}
