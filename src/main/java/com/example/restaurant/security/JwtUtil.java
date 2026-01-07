package com.example.restaurant.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${token.secret}")
    private String secretKeyString;

    @Value("${token.time:24h}")
    private String expirationTime;


    private SecretKey getSecretKey() {
        byte[] keyBytes = secretKeyString.trim().getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }


    private long parseExpirationTime(String expirationTime) {
        expirationTime = expirationTime.trim().toLowerCase();
        
        if (expirationTime.endsWith("h")) {
            long hours = Long.parseLong(expirationTime.substring(0, expirationTime.length() - 1));
            return hours * 60 * 60 * 1000;
        } else if (expirationTime.endsWith("m")) {
            long minutes = Long.parseLong(expirationTime.substring(0, expirationTime.length() - 1));
            return minutes * 60 * 1000;
        } else if (expirationTime.endsWith("d")) {
            long days = Long.parseLong(expirationTime.substring(0, expirationTime.length() - 1));
            return days * 24 * 60 * 60 * 1000;
        }
        
        return 24 * 60 * 60 * 1000;
    }


    public String generateToken(UserDetails userDetails) {
        Date now = new Date();
        Date expiration = new Date(now.getTime() + parseExpirationTime(expirationTime));

        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .setIssuedAt(now)
                .setExpiration(expiration)
                .signWith(getSecretKey(), SignatureAlgorithm.HS256)
                .compact();
    }


    public String extractUsername(String token) throws JwtException {
        return extractClaims(token).getSubject();
    }


    private Claims extractClaims(String token) throws JwtException {
        return Jwts.parserBuilder()
                .setSigningKey(getSecretKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Boolean isTokenExpired(String token) {
        try {
            Date expiration = extractClaims(token).getExpiration();
            return expiration.before(new Date());
        } catch (JwtException e) {
            return true;
        }
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        try {
            final String tokenUsername = extractUsername(token);
            return (tokenUsername.equals(userDetails.getUsername()) && !isTokenExpired(token));
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
