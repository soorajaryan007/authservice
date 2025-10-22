package com.example.authservice.util;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
    // IMPORTANT: Use a secure, configured secret in a real application
    private final String SECRET = "your-very-secret-key-that-is-long-and-secure";
    private final long EXPIRATION_TIME = 86_400_000; // 1 day in milliseconds

    public String generateToken(String username) {
        return JWT.create()
                .withSubject(username)
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .sign(Algorithm.HMAC512(SECRET.getBytes()));
    }
}