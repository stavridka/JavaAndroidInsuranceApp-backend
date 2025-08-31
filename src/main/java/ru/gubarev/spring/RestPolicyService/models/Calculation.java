package ru.gubarev.spring.RestPolicyService.models;


import jakarta.persistence.*;

@Entity
@Table(name="Calculation")
public class Calculation {

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    @Column(name="deal_id")
    private String dealId;


    @Column(name="premium")
    private double premium;


    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="user_id", referencedColumnName = "id")
    private Uuser user;


    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="auto_id", referencedColumnName = "id")
    private Auto auto;



    public Calculation() {}

    public Calculation(String dealId, double premium, Uuser user, Auto auto) {
        this.dealId = dealId;
        this.premium = premium;
        this.user = user;
        this.auto = auto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDealId() {
        return dealId;
    }

    public void setDealId(String dealId) {
        this.dealId = dealId;
    }

    public double getPremium() {
        return premium;
    }

    public void setPremium(double premium) {
        this.premium = premium;
    }

    public Uuser getUser() {
        return user;
    }

    public void setUser(Uuser user) {
        this.user = user;
    }

    public Auto getAuto() {
        return auto;
    }

    public void setAuto(Auto auto) {
        this.auto = auto;
    }

}
