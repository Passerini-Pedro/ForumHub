package com.alura.forumhub.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import java.util.Date;

@Service
public class TokenService {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private Long expirationMillis;

    public String gerarToken(Authentication authentication) {
        String subject = authentication.getName(); // email
        Date now = new Date();
        Date expiresAt = new Date(now.getTime() + expirationMillis);
        Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
        return JWT.create()
                .withIssuer("forumhub")
                .withSubject(subject)
                .withIssuedAt(now)
                .withExpiresAt(expiresAt)
                .sign(algorithm);
    }

    public String getEmailFromToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
            return JWT.require(algorithm).withIssuer("forumhub").build().verify(token).getSubject();
        } catch (JWTVerificationException ex) {
            return null;
        }
    }

    public boolean isTokenValid(String token) {
        return getEmailFromToken(token) != null;
    }
}