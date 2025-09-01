package com.socialplatformapi.service;

import com.socialplatformapi.config.CustomAuthentication;
import com.socialplatformapi.exception.auth.InvalidCredentialsException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class JwtService {

    @Value("${app.security.jwt.secret}")
    private String secret;

    @Value("${app.security.jwt.expiration}")
    private long expirationMs;


    public String generateToken(String username, String email, String role) {
        Instant now = Instant.now();
        Instant expiresAt = now.plus(expirationMs, ChronoUnit.MILLIS);

        return Jwts.builder()
                .claim("username", username)
                .claim("email", email)
                .claim("role", role)
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiresAt))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .compact();
    }


    public long getExpirationTimestamp() {
        return Instant.now().plus(expirationMs, ChronoUnit.MILLIS).toEpochMilli();
    }

    public Authentication parseToken(String token) {  //JWT-ს ვაქცევთ CustomAuthentication-ის ობიექტად
        try {
            Jws<Claims> claimsJws = Jwts.parser()
                    .verifyWith(Keys.hmacShaKeyFor(secret.getBytes()))
                    .build()
                    .parseSignedClaims(token);

            Claims claims = claimsJws.getPayload();

            return new CustomAuthentication(
                    claims.get("role", String.class),
                    claims.get("email", String.class),
                    claims.get("username", String.class)
            );
        } catch (JwtException e) {
            throw new InvalidCredentialsException("Invalid or expired token");
        }
    }
}
