package ru.gubarev.spring.RestPolicyService.models;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="Uuser")
public class Uuser {

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="nickname")
    private String nickname;

    @Column(name="email")
    private String email;

    @Column(name="telephone")
    private String telephone;

    @Column(name="role")
    private String role;

    @Column(name="password")
    private String password;


    public Uuser() {}

    public Uuser(int id, String nickname, String email, String telephone, String role, String password) {
        this.id = id;
        this.nickname = nickname;
        this.email = email;
        this.telephone = telephone;
        this.role = role;
        this.password = password;
    }

}
