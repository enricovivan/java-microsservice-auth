package br.com.klincloud.auth_service.controllers;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.klincloud.auth_service.dtos.Auth.Login.LoginRequestDto;
import br.com.klincloud.auth_service.dtos.Auth.Login.LoginResponseDto;
import br.com.klincloud.auth_service.dtos.Auth.Register.RegisterRequestDto;
import br.com.klincloud.auth_service.dtos.Auth.Register.RegisterResponseDto;
import br.com.klincloud.auth_service.services.JwtService;
import br.com.klincloud.auth_service.services.Auth.AuthService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController (AuthService authService) {
        this.authService = authService;
    }
    
    // rota login
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto req){

        return ResponseEntity.status(200).body(authService.login(req));

    }

    // rota register
    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDto> register(
        @Valid @RequestBody RegisterRequestDto req
    ) {
        return null;
    }

}
