package ru.gubarev.spring.RestPolicyService.models;


import jakarta.persistence.*;

@Entity
@Table(name="Auto")
public class Auto {

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="brand")
    private String brand;

    @Column(name="model")
    private String model;

    @Column(name="number")
    private String number;

    @Column(name="pass_quantity")
    private int passQuantity;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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
