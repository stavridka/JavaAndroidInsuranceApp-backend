package ru.gubarev.spring.RestPolicyService.controllers;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.gubarev.spring.RestPolicyService.dto.CalculationDTO;
import ru.gubarev.spring.RestPolicyService.dto.PolicyDTO;
import ru.gubarev.spring.RestPolicyService.models.*;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Calculation.CalculationData;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Calculation.CalculationAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Documents.DocumentsAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Documents.DocumentsData;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Import.ImportAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Import.ImportData;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.MyCalculations.UserCalculationsAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.MyPolicies.UserPoliciesAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Url.PaymentLinkAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Url.PaymentLinkData;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Calculation.CalcRequest;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.ImportCalculation.ImportRequest;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Url.PaymentLinkRequest;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Calculation.CalcResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Documents.DocumentsResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Import.ImportResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Signing.SignResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Url.PaymentLinkResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.services.ReninsService;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Token.TokenResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.utils.Base64Converter;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.utils.BodyConstructor;
import ru.gubarev.spring.RestPolicyService.security.UuserDetails;
import ru.gubarev.spring.RestPolicyService.services.*;
import ru.gubarev.spring.RestPolicyService.utils.DtoConverter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


@RestController
public class MainController {

    private final ReninsService reninsService;
    private final BodyConstructor bodyConstructor;
    private final Base64Converter converter;
    private final DtoConverter dtoConverter;
    private final UuserService userService;
    private final AutoService autoService;
    private final CalculationService calculationService;
    private final ConsumerService consumerService;
    private final PolicyService policyService;


    @Autowired
    public MainController(ReninsService reninsService, BodyConstructor bodyConstructor, Base64Converter converter, DtoConverter dtoConverter, UuserService userService, AutoService autoService, CalculationService calculationService, ConsumerService consumerService, PolicyService policyService) {
        this.reninsService = reninsService;
        this.bodyConstructor = bodyConstructor;
        this.converter = converter;
        this.dtoConverter = dtoConverter;
        this.userService = userService;
        this.autoService = autoService;
        this.calculationService = calculationService;
        this.consumerService = consumerService;
        this.policyService = policyService;
    }



    @GetMapping("/test")
    @ResponseBody
    public String test() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UuserDetails userDetails = (UuserDetails) auth.getPrincipal();
        return userDetails.getUsername();

    }


    @PostMapping("/calculate")
    public CalculationAndrResponse calculate(@RequestBody CalculationData calcData, BindingResult bindingResult) throws IOException {


        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UuserDetails userDetails = (UuserDetails) auth.getPrincipal();

        CalcRequest calcRequest = bodyConstructor.createCalcBody(calcData);

        String accessToken = reninsService.getToken().getToken();
        CalcResponse res = reninsService.getCalc(accessToken, calcRequest);

        Auto auto = dtoConverter.convertToAuto(calcData.getAuto());
        Uuser user = userService.getByUsername(userDetails.getUsername());
        Calculation calc = new Calculation(res.getModel().getDeal().getDealId(),  res.getModel().getDeal().getPremium(), user, auto);
        autoService.save(auto);
        calculationService.save(calc);

        return bodyConstructor.createCalcResponseBody(res);

    }


    @PostMapping("/import/fromCalculation")
    public ImportAndrResponse importFromCalculation(@RequestBody ImportData importData) throws IOException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UuserDetails userDetails = (UuserDetails) auth.getPrincipal();

        ImportRequest importRequest = bodyConstructor.createImportBody(importData);

        String accessToken = reninsService.getToken().getToken();
        ImportResponse res = reninsService.getImport(accessToken, importRequest);

        Calculation calc = calculationService.getByDealId(importData.getDealId());
        Auto auto = autoService.getById(calc.getAuto().getId());
        Uuser user = userService.getByUsername(userDetails.getUsername());
        Consumer consumer = dtoConverter.convertToConsumer(importData.getConsumer());
        Policy policy = new Policy(res.getModel().getDeal().getDealId(),
                res.getModel().getDeal().getPremium(), "READY_TO_SIGN",
                auto, consumer, user);
        consumerService.save(consumer);
        policyService.save(policy);
        calculationService.deleteByDealId(importData.getDealId());

        return bodyConstructor.createImportResponseBody(res);

    }


    @PostMapping("/getPaymentLink")
    public PaymentLinkAndrResponse getPaymentLink(@RequestBody PaymentLinkData paymentLinkData) throws IOException {

        PaymentLinkRequest paymentLinkRequest = bodyConstructor.createPaymentLinkBody(paymentLinkData);

        String accessToken = reninsService.getToken().getToken();
        PaymentLinkResponse res = reninsService.getPaymentLink(accessToken, paymentLinkRequest);


        return bodyConstructor.createPaymentLinkResponseBody(res);
    }

    @PostMapping("/signPolicy")
    public DocumentsAndrResponse signPolicy(@RequestBody DocumentsData documentsData) throws IOException {

        String accessToken = reninsService.getToken().getToken();

        SignResponse sign = reninsService.signPolicy(accessToken, documentsData);
        System.out.println(sign.getIsSuccess());
        if (sign.getIsSuccess()){
            DocumentsResponse res = reninsService.getDocuments(accessToken, documentsData);

            Policy policy = policyService.getByDealId(documentsData.getDealId());
            policy.setStatus("SIGNED");
            policyService.save(policy);

            Consumer consumer = policy.getConsumer();
            Auto auto = policy.getAuto();
            String filename = "Полис_"+auto.getBrand()+"_"+auto.getModel()+"_"+consumer.getLastName()+"_"+consumer.getName()+"_"+consumer.getMiddleName();
            /*converter.getBase64Pdf(res.getModel().getFileData(), "D:/stavridka/доки/", filename);*/


            return bodyConstructor.createDocumentsResponseBody(filename,res);
        }
        return null;

    }


    @PostMapping("/getPolicy")
    public DocumentsAndrResponse getPolicy(@RequestBody DocumentsData documentsData) throws IOException {

        String accessToken = reninsService.getToken().getToken();

        DocumentsResponse res = reninsService.getDocuments(accessToken, documentsData);

        Policy policy = policyService.getByDealId(documentsData.getDealId());

        Consumer consumer = policy.getConsumer();
        Auto auto = policy.getAuto();
        String filename = "Полис_"+auto.getBrand()+"_"+auto.getModel()+"_"+consumer.getLastName()+"_"+consumer.getName()+"_"+consumer.getMiddleName();


        return bodyConstructor.createDocumentsResponseBody(filename,res);
    }


    @GetMapping("/getUserCalculations")
    public UserCalculationsAndrResponse getUserCalculations(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UuserDetails userDetails = (UuserDetails) auth.getPrincipal();

        List<Calculation> calculations = calculationService.getAllByUserId(userDetails.getUser().getId());
        List<CalculationDTO> calculationDTOS = new ArrayList<>();
        for (Calculation c : calculations){
            calculationDTOS.add(dtoConverter.convertToCalculationDTO(c));
        }

        return bodyConstructor.userCalculationsAndrResponse(calculationDTOS);

    }


    @GetMapping("/getUserPolicies/unsigned")
    public UserPoliciesAndrResponse getUserUnsigned(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UuserDetails userDetails = (UuserDetails) auth.getPrincipal();

        List<Policy> policies = policyService.getAllByUserIdAndStatus(userDetails.getUser().getId(), "READY_TO_SIGN");
        List<PolicyDTO> policyDTOS = new ArrayList<>();
        for (Policy p : policies){
            policyDTOS.add(dtoConverter.convertToPolicyDTO(p));
        }

        return  bodyConstructor.userPoliciesAndrResponse(policyDTOS);
    }


    @GetMapping("/getUserPolicies/signed")
    public UserPoliciesAndrResponse getUserPolicies(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UuserDetails userDetails = (UuserDetails) auth.getPrincipal();

        List<Policy> policies = policyService.getAllByUserIdAndStatus(userDetails.getUser().getId(), "SIGNED");
        List<PolicyDTO> policyDTOS = new ArrayList<>();
        for (Policy p : policies){
            policyDTOS.add(dtoConverter.convertToPolicyDTO(p));
        }

        return  bodyConstructor.userPoliciesAndrResponse(policyDTOS);

    }


    @PostMapping("/revoke_token")
    public TokenResponse revokeToken(){
        return reninsService.getToken();
     }


}
