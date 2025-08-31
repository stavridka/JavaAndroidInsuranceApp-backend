package ru.gubarev.spring.RestPolicyService.models;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="Policy")
@Getter
@Setter
public class Policy {

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    @Column(name="deal_id")
    private String dealId;

    @Column(name="premium")
    private Double premium;

    @Column(name="status")
    private String status;


    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="auto_id", referencedColumnName = "id")
    private Auto auto;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="consumer_id", referencedColumnName = "id")
    private Consumer consumer;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="user_id", referencedColumnName = "id")
    private Uuser user;

    public Policy() {
    }

    public Policy(String dealId, Double premium, String status, Auto auto, Consumer consumer, Uuser user) {
        this.dealId = dealId;
        this.premium = premium;
        this.status = status;
        this.auto = auto;
        this.consumer = consumer;
        this.user = user;
    }
}
