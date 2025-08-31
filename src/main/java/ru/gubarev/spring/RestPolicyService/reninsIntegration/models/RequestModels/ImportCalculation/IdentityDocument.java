package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.ImportCalculation;

public class IdentityDocument {


    private String series;
    private String number;
    private String dateIssue;
    private String identityDocumentTypeCode;
    private String citizenshipCode;


    public IdentityDocument(String series, String number, String dateIssue, String identityDocumentTypeCode, String citizenshipCode) {
        this.series = series;
        this.number = number;
        this.dateIssue = dateIssue;
        this.identityDocumentTypeCode = identityDocumentTypeCode;
        this.citizenshipCode = citizenshipCode;
    }


    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getDateIssue() {
        return dateIssue;
    }

    public void setDateIssue(String dateIssue) {
        this.dateIssue = dateIssue;
    }

    public String getIdentityDocumentTypeCode() {
        return identityDocumentTypeCode;
    }

    public void setIdentityDocumentTypeCode(String identityDocumentTypeCode) {
        this.identityDocumentTypeCode = identityDocumentTypeCode;
    }

    public String getCitizenshipCode() {
        return citizenshipCode;
    }

    public void setCitizenshipCode(String citizenshipCode) {
        this.citizenshipCode = citizenshipCode;
    }
}
