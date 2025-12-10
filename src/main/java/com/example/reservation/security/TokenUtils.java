package com.example.reservation.security;

import com.example.reservation.entities.User;
import com.example.reservation.exceptions.TokenException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class TokenUtils {

    static long expirationTime = 1000 * 60 * 60; // 1 hour
    private static final String SECRET_KEY = "mySecretKey1fdsafasfasdfasdfdsafgwert34tg3w4ty3y35yt32345";
    private static final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    public static String generateToken(User user) {
        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("email", user.getEmail())
                .setIssuedAt(new Date())
                .signWith(key)
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .compact();
    }

    public static String tokenValidation(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            return claims.getSubject();
        } catch (ExpiredJwtException e) {
            throw new TokenException("Token is Expired", HttpStatus.UNAUTHORIZED);
        } catch (JwtException e) {
            throw new TokenException("Invalid Token", HttpStatus.UNAUTHORIZED);
        }

    }
}
