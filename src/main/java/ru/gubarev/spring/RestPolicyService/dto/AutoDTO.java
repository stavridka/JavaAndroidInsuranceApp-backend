package ru.gubarev.spring.RestPolicyService.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

public class AutoDTO {

    @NotEmpty(message = "Заполните поле - марка")
    private String brand;

    @NotEmpty(message = "Заполните поле - модель")
    private String model;

    @NotEmpty(message = "Заполните поле - регистрационный номер")
    private String number;

    @NotEmpty(message = "Заполните поле - количество пассажиров")
    @Max(value=6, message = "Количество пассажиров: 1-6")
    @Min(value=0, message = "Количество пассажиров: 1-6")
    private int passQuantity;


    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public int getPassQuantity() {
        return passQuantity;
    }

    public void setPassQuantity(int passQuantity) {
        this.passQuantity = passQuantity;
    }
}
