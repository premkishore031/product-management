package com.product_management.config;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;

import java.nio.charset.StandardCharsets;

@Component
public class JwtUtil {

    private final String SECRET = "mysecretkeymysecretkeymysecretkey123";

    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    // ✅ Access Token (Short expiry)
    public String generateAccessToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60)) // 1 min
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 10)) // 10 s
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60  * 1)) // 5 min
                .signWith(key)
                .compact();
    }

    // ✅ Refresh Token (Long expiry)
    public String generateRefreshToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .claim("role", role)
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 10)) // 1 ms
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 3)) // 3 min
//                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hours
                .signWith(key)
                .compact();
    }

    // ✅ Extract Username
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }
    
 // ✅ Extract Role
    public String extractRole(String token) {
    	System.out.println("role::"+getClaims(token)
        .get("role", String.class));
        return getClaims(token)
                .get("role", String.class);
    }

    // ✅ Validate Token
    public boolean validateToken(String token) {
        try {
            getClaims(token);
            return true;
        } catch (ExpiredJwtException e) {
            System.out.println("Token expired");
        } catch (JwtException e) {
            System.out.println("Invalid token");
        }
        return false;
    }

    // ✅ Check Expiry
    public boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    // ✅ Common method
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}