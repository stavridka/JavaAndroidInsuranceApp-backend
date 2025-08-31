package ru.gubarev.spring.RestPolicyService.reninsIntegration.utils;

import org.springframework.stereotype.Component;
import ru.gubarev.spring.RestPolicyService.dto.CalculationDTO;
import ru.gubarev.spring.RestPolicyService.dto.PolicyDTO;
import ru.gubarev.spring.RestPolicyService.models.Calculation;
import ru.gubarev.spring.RestPolicyService.models.Document;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Calculation.CalculationData;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Calculation.CalculationAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Documents.DocumentsAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Import.ImportAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Import.ImportData;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.MyCalculations.UserCalculationsAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.MyPolicies.UserPoliciesAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Url.PaymentLinkAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Url.PaymentLinkData;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Calculation.CalcAuto;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Calculation.CalcDeal;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Calculation.CalcModel;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Calculation.CalcRequest;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.ImportCalculation.*;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Url.PaymentLinkRequest;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Calculation.CalcResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Documents.DocumentsResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Import.ImportResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Url.PaymentLinkResponse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Component
public class BodyConstructor {

    public BodyConstructor() {}


    public CalcRequest createCalcBody(CalculationData data) {

        List<Map<String, Integer>> auto = new ArrayList<>();
        Map<String, Integer> firstAuto = new HashMap<String, Integer>();
        firstAuto.put("dealObjects", 1);
        auto.add(firstAuto);

        CalcDeal calcDeal = new CalcDeal(1, "osgop",
                "2024-11-04T00:00:00", auto );


        CalcAuto calcAuto = new CalcAuto(data.getAuto().getNumber(),
                data.getAuto().getPassQuantity(),
                data.getAuto().getBrand(),
                data.getAuto().getModel(),
                "2020",
                "2020-01-01");

        List<Map<String, Object>> dealObjects = new ArrayList<Map<String, Object>>();
        Map<String, Object> firstDealObject = new HashMap<String, Object>();

        firstDealObject.put("id", 1);
        firstDealObject.put("type", "auto");
        firstDealObject.put("auto", calcAuto);
        dealObjects.add(firstDealObject);


        CalcModel model = new CalcModel(calcDeal, dealObjects);
        return new CalcRequest(0, model);
    }

    public CalculationAndrResponse createCalcResponseBody(CalcResponse response) {

        CalculationAndrResponse calcResponse = new CalculationAndrResponse();
        calcResponse.setPremium(response.getModel().getDeal().getPremium());
        calcResponse.setDealId(response.getModel().getDeal().getDealId());

        return calcResponse;
    }

    public ImportRequest createImportBody(ImportData data) {

        List<Map<String, Object>> addresses = new ArrayList<>();
        Map<String, Object> firstAddress = new HashMap<String, Object>();
        firstAddress.put("description", data.getConsumer().getDescription());
        firstAddress.put("country", data.getConsumer().getCountry());
        firstAddress.put("region", data.getConsumer().getRegion());
        firstAddress.put("city", "");
        addresses.add(firstAddress);

        Person person = new Person(data.getConsumer().getBirth(), data.getConsumer().getLastName(),
                data.getConsumer().getName(), data.getConsumer().getMiddleName(),
                data.getConsumer().getEmail(),
                data.getConsumer().getTelephone(),
                false,
                data.getConsumer().getInn(), addresses);

        IdentityDocument document = new IdentityDocument(data.getConsumer().getSeries(), data.getConsumer().getNumber(),
                data.getConsumer().getDateIssue(), "PASSPORT", "643");

        List<Map<String, Object>> dealObjects = new ArrayList<Map<String, Object>>();
        Map<String, Object> firstDealObject = new HashMap<String, Object>();
        firstDealObject.put("id", 1);
        firstDealObject.put("type", "person");
        firstDealObject.put("person", person);
        firstDealObject.put("identityDocument", document);
        dealObjects.add(firstDealObject);

        Insurant insurant = new Insurant("1");

        ImportDeal importDeal = new ImportDeal("1",  "osgop",
                "2024-11-04T00:00:00", data.getDealId(), insurant );

        ImportModel model = new ImportModel(importDeal, dealObjects);

        return new ImportRequest("1", model);

    }

    public ImportAndrResponse createImportResponseBody(ImportResponse response) {

        ImportAndrResponse importResponse = new ImportAndrResponse();
        importResponse.setPremium(response.getModel().getDeal().getPremium());
        importResponse.setDealId(response.getModel().getDeal().getDealId());

        return importResponse;
    }

    public PaymentLinkRequest createPaymentLinkBody(PaymentLinkData data) {
        return new PaymentLinkRequest(data.getDealId(), "http://localhost:8081/test", "http://localhost:8081/test");
    }


    public PaymentLinkAndrResponse createPaymentLinkResponseBody(PaymentLinkResponse response) {
        return new PaymentLinkAndrResponse(response.getPaymentUrl());
    }


    public DocumentsAndrResponse createDocumentsResponseBody(String filename, DocumentsResponse res) {

        return new DocumentsAndrResponse(filename, res.getModel().getFileData());

    }

    public UserCalculationsAndrResponse userCalculationsAndrResponse(List<CalculationDTO> calcs){
        return new UserCalculationsAndrResponse(calcs);
    }

    public UserPoliciesAndrResponse userPoliciesAndrResponse(List<PolicyDTO> pols) {
        return new UserPoliciesAndrResponse(pols);
    }

}
