package com.fullstack.Services;

import com.fullstack.Entities.Login;
import com.fullstack.dtos.LoginRequestDto;
import com.fullstack.dtos.LoginResponseDto;
import com.fullstack.repositories.LoginRepository;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private LoginRepository loginRepository;

    public LoginService(LoginRepository loginRepository){
        this.loginRepository=loginRepository;
    }

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Login login =new Login();
        login.setUsername(loginRequestDto.getUsername());
        login.setPassword(loginRequestDto.getPassword());
        login.setIsactive(true);

        Login saveLogindetails= loginRepository.save(login);

        LoginResponseDto loginResponseDto=new LoginResponseDto();
        loginResponseDto.setUsername(saveLogindetails.getUsername());
        loginResponseDto.setMessage("Login successfully happens here !");
        return loginResponseDto;
    }
}
