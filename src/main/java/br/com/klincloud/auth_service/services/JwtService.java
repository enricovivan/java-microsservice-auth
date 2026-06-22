package br.com.klincloud.auth_service.services;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import br.com.klincloud.auth_service.models.UserModel;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
    
    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private String expirationTime;


    // gera token com o id)
    public String generateToken(UserModel user) {
        return generateToken(new HashMap<>(), user);
    }

    // gera token com outras claims, com role, etx
    public String generateToken(Map<String, Object> extraClaims, UserModel user) {
        return Jwts.builder()
            .claims(extraClaims)
            .subject(user.getId().toString())
            .issuedAt(new Date(System.currentTimeMillis()))
            .expiration(new Date(System.currentTimeMillis() + expirationTime))
            .signWith(getSignInKey(), Jwts.SIG.HS256)
            .compact();
    }

    // extrai o id
    public UUID extractId(String token){
        return UUID.fromString(extractAllClaims(token).getSubject());
    }

    // verifica se o token é válido pertence ao usuário e é válido
    public boolean isTokenValid(String token, UserModel user) {
        final UUID id = extractId(token);
        return (id.equals(user.getId())) && !isTokenExpired(token);
    }

    // verifica se o token está expirado
    public boolean isTokenExpired(String token){
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    // extrai todas as claims do token
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
            .verifyWith(getSignInKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }

    private SecretKey getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

}
