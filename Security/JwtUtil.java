package com.Healthcare.MicroHealth.Security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.function.Function;

@Component
public class JwtUtil {

    // Secret key for signing the JWT (keep it long and secure)
    private static final String SECRET_KEY = "your_super_secret_key_which_should_be_very_long_and_secure";

    // Token validity in milliseconds (e.g., 1 hour)
    private static final long EXPIRATION_TIME = 1000 * 60 * 60;

    // Generate token for a username
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)              // Who the token is for
                .setIssuedAt(new Date())           // When token was issued
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // Expiry
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY) // Sign with HS256 & secret
                .compact();
    }

    // Extract username from token
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Extract any claim using a resolver function
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
        return claimsResolver.apply(claims);
    }

    // Validate token
    public boolean validateToken(String token, String username) {
        return username.equals(extractUsername(token)) && !isTokenExpired(token);
    }

    // Check if token is expired
    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }
}
