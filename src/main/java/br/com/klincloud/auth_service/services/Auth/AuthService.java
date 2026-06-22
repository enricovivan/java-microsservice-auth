package br.com.klincloud.auth_service.services.Auth;

import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.com.klincloud.auth_service.dtos.Auth.Login.LoginRequestDto;
import br.com.klincloud.auth_service.dtos.Auth.Login.LoginResponseDto;
import br.com.klincloud.auth_service.models.UserModel;
import br.com.klincloud.auth_service.services.JwtService;

@Service
public class AuthService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserService userService, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // login
    public LoginResponseDto login(LoginRequestDto req) {

        // busca se o usuário existe, pelo usuário, se existir, salva em parametro
        Optional<UserModel> user = userService.findByUsername(req.getUsername());

        if (!user.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado");
        }

        // bate com a senha agora
        if (!passwordEncoder.matches(req.getPassword(), user.get().getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Senha incorreta para o usuário informado");
        }

        // se passou pelas duas checagens, gera o token
        String token = jwtService.generateToken(user.get());

        return new LoginResponseDto(
            token
        );

    }

}
