package com.fullstack.dtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class LoginRequestDto {

    @NotBlank(message = "Username is required !")
    @Size(min = 3, max = 15 , message = " Username length lies between 3 and 15 .")
    private String username;

    @NotBlank(message = "Password is Required !")
    private String password;

    private boolean isactive;

}
