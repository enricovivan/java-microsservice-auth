package br.com.klincloud.auth_service.dtos.Auth.Register;

import br.com.klincloud.auth_service.models.UserModel;

public class RegisterResponseDto {
    
    private String access_token;
    private UserModel user;
    
    public RegisterResponseDto(String access_token, UserModel user) {
        this.access_token = access_token;
        this.user = user;
    }

    public String getAccess_token() {
        return access_token;
    }

    public UserModel getUser() {
        return user;
    }

    
}
