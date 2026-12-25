package com.techmasters.student.Mgntsys.config;

import com.techmasters.student.Mgntsys.models.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String extractUsername(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean isValid(String token, String expectedUser) {
        String username = extractUsername(token);
        return username.equals(expectedUser);
    }

    // Old version for flexibility
    public String generateToken(String email, String roleName) {
        Date now = new Date();

        return Jwts.builder()
                .subject(email)
                .claim("role", roleName)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expiration))
                .signWith(getKey())
                .compact();
    }

    // ✅ Overloaded: takes entire User object
    public String generateToken(User user) {
        return generateToken(user.getEmail(), user.getRole().getName());
    }
}
