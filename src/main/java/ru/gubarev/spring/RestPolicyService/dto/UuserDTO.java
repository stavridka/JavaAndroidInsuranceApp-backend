package ru.gubarev.spring.RestPolicyService.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UuserDTO {

    @NotEmpty(message = "Имя не должно быть пустым")
    @Size(min = 2, max = 50, message = "Длина имени 2-50 символов")
    private String nickname;

    @Email(message="неверный почтовый формат")
    private String email;


    private String telephone;

    @NotEmpty(message = "Пароль не должен быть пустым")
    @Size(min = 2, max = 50, message = "Длина пароля 2-50 символов")
    private String password;


    public UuserDTO() {
    }


}
