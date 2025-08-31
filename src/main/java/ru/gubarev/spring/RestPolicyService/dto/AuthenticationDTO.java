package ru.gubarev.spring.RestPolicyService.dto;


public class AuthenticationDTO {


    private String nickname;
    private String password;


    public String getNickname() {
        return nickname;
    }

    public void setNickname(String username) {
        this.nickname = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
