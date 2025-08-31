package ru.gubarev.spring.RestPolicyService.models;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name="Consumer")
@Getter
@Setter
public class Consumer {

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    @Column(name="last_name")
    private String lastName;

    @Column(name="name")
    private String name;

    @Column(name="middle_name")
    private String middleName;

    @Column(name="birth")
    private String birth;

    @Column(name="telephone")
    private String telephone;

    @Column(name="series")
    private String series;

    @Column(name="number")
    private String number;

    @Column(name="date_issue")
    private String dateIssue;

    @Column(name="inn")
    private String inn;

    @Column(name="country")
    private String country;

    @Column(name="region")
    private String region;

    @Column(name="description")
    private String description;

    @Column(name="email")
    private String email;






}
