package ru.gubarev.spring.RestPolicyService.reninsIntegration.models.RequestModels.Calculation;

public class CalcAuto {

    private String registrationNumber;
    private int passengersQuantity;
    private String autoBrandName;
    private String autoModelName;
    private String autoYearOfIssueCode;
    private String autoYearOfIssueValue;

    public CalcAuto(String registrationNumber, int passengersQuantity, String autoBrandName, String autoModelName, String autoYearOfIssueCode, String autoYearOfIssueValue) {
        this.registrationNumber = registrationNumber;
        this.passengersQuantity = passengersQuantity;
        this.autoBrandName = autoBrandName;
        this.autoModelName = autoModelName;
        this.autoYearOfIssueCode = autoYearOfIssueCode;
        this.autoYearOfIssueValue = autoYearOfIssueValue;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public int getPassengersQuantity() {
        return passengersQuantity;
    }

    public void setPassengersQuantity(int passengersQuantity) {
        this.passengersQuantity = passengersQuantity;
    }

    public String getAutoBrandName() {
        return autoBrandName;
    }

    public void setAutoBrandName(String autoBrandName) {
        this.autoBrandName = autoBrandName;
    }

    public String getAutoModelName() {
        return autoModelName;
    }

    public void setAutoModelName(String autoModelName) {
        this.autoModelName = autoModelName;
    }

    public String getAutoYearOfIssueCode() {
        return autoYearOfIssueCode;
    }

    public void setAutoYearOfIssueCode(String autoYearOfIssueCode) {
        this.autoYearOfIssueCode = autoYearOfIssueCode;
    }

    public String getAutoYearOfIssueValue() {
        return autoYearOfIssueValue;
    }

    public void setAutoYearOfIssueValue(String autoYearOfIssueValue) {
        this.autoYearOfIssueValue = autoYearOfIssueValue;
    }
}
