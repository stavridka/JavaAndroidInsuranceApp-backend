package ru.gubarev.spring.RestPolicyService.reninsIntegration.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Documents.DocumentsAndrResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Documents.DocumentsData;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.androidModels.Url.PaymentLinkData;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Calculation.CalcRequest;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.ImportCalculation.ImportRequest;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Url.PaymentLinkRequest;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Calculation.CalcResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Documents.DocumentsResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Import.ImportResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Signing.SignResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Token.TokenResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.models.ResponseModels.Url.PaymentLinkResponse;
import ru.gubarev.spring.RestPolicyService.reninsIntegration.utils.Base64Converter;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@Service
public class ReninsService {

    private final RestClient restClient = RestClient.create();


    @Value("${tokenUrl}")
    private String tokenUrl;

    @Value("${rootUrl}")
    private String rootUrl;

    @Value("${consumerKey}")
    private String consumerKey;

    @Value("${consumerSecret}")
    private String consumerSecret;


    @Autowired
    public ReninsService(Base64Converter converter) {
    }


    public TokenResponse getToken() {


        String authString = consumerKey + ":" + consumerSecret;
        String authHeader = "Basic " + Base64.getEncoder().encodeToString(authString.getBytes());

        MultiValueMap<String, String> headers = new LinkedMultiValueMap<>();

        headers.add("Content-Type", "application/x-www-form-urlencoded");
        headers.add("grant_type", "client_credentials");
        headers.add("validity_period", "3600");

        URI uri = URI.create(tokenUrl);

        ResponseEntity<TokenResponse> req = restClient.post()
                .uri(uri)
                .header("Authorization", authHeader)
                .body(headers)
                .retrieve()
                .toEntity(TokenResponse.class);


        return req.getBody();
    }

    public CalcResponse getCalc(String accessToken, CalcRequest body) {

        ResponseEntity<CalcResponse> calc = restClient.post()
                .uri(rootUrl + "/calculate")
                .contentType(MediaType.APPLICATION_JSON)
                .header("login", "test")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + accessToken)
                .body(body)
                .retrieve()
                .toEntity(CalcResponse.class);


        return calc.getBody();
    }

    public ImportResponse getImport(String accessToken, ImportRequest body) {

        ResponseEntity<ImportResponse> imp = restClient.post()
                .uri(rootUrl + "/import/fromCalculation")
                .contentType(MediaType.APPLICATION_JSON)
                .header("login", "test")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + accessToken)
                .body(body)
                .retrieve()
                .toEntity(ImportResponse.class);


        return imp.getBody();
    }

    public PaymentLinkResponse getPaymentLink(String accessToken, PaymentLinkRequest headers) {


        ResponseEntity<PaymentLinkResponse> link = restClient.post()
                .uri(rootUrl + "/policy/" + headers.getPolicyId() +
                        "/payment/link?successUrl=" + headers.getSuccessUrl() +
                        "&failUrl=" + headers.getFailUrl())
                .header("login", "test")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + accessToken)
                .header("successUrl", headers.getSuccessUrl())
                .header("failUrl", headers.getFailUrl())
                .retrieve()
                .toEntity(PaymentLinkResponse.class);


        return link.getBody();

    }

    public SignResponse signPolicy(String accessToken, DocumentsData data){

        ResponseEntity<SignResponse> blank = restClient.post()
                .uri(rootUrl + "/policy/" +data.getDealId()+"/payment/confirm")
                .header("login", "test")
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + accessToken)
                .retrieve()
                .toEntity(SignResponse.class);


        return blank.getBody();

    }

    public DocumentsResponse getDocuments(String accessToken, DocumentsData data) {


        ResponseEntity<DocumentsResponse> blank = restClient.post()
                .uri(rootUrl + "/print/policy/" +data.getDealId()+"/blank")
                .header("login", "test")
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + accessToken)
                .retrieve()
                .toEntity(DocumentsResponse.class);



        return blank.getBody();



    }

}