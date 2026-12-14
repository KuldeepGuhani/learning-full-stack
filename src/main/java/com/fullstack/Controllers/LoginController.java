package com.fullstack.Controllers;

import com.fullstack.Entities.Login;
import com.fullstack.Services.LoginService;
import com.fullstack.dtos.LoginRequestDto;
import com.fullstack.dtos.LoginResponseDto;
import jakarta.validation.Valid;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
//@Profile("dev")
public class LoginController {

    private LoginService loginService;

    public LoginController(LoginService loginService){
        this.loginService=loginService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> loginForm(@Valid @RequestBody LoginRequestDto loginRequestDto){
       LoginResponseDto loginResponseDto= loginService.login(loginRequestDto);
       return ResponseEntity.status(HttpStatus.CREATED).body(loginResponseDto);
    }
}
