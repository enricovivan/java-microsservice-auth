package br.com.klincloud.auth_service.dtos.Auth.Login;

public class LoginResponseDto {
    private String access_token;

    public LoginResponseDto(String access_token) {
        this.access_token = access_token;
    }

    public String getAccess_token() {
        return access_token;
    }

    public void setAccess_token(String access_token) {
        this.access_token = access_token;
    }
    
}
