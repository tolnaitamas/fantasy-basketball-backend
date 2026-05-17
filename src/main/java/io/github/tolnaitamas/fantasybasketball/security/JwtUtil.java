package io.github.tolnaitamas.fantasybasketball.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

/**
 * Utility component for managing the lifecycle of JSON Web Tokens (JWT).
 * This class provides methods to generate new tokens, validate existing ones,
 * and extract specific claims such as usernames and roles, ensuring secure
 * communication between the client and the server.
 */
@Component
public class JwtUtil {

    /** The secret key used for signing and verifying tokens, injected from application properties. */
    @Value("${jwt.secret}")
    private String secretKey;

    /** The duration in milliseconds for which a generated token remains valid. */
    @Value("${jwt.expiration}")
    private long expirationTime;

    /**
     * Internal helper to transform the configured secret string into a cryptographic HMAC key.
     * @return the signing {@link Key}
     */
    private Key getSigningKey() {
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * Generates a signed JWT for a specific user containing their identity and role.
     *
     * @param username the username to be set as the token's subject
     * @param role     the security role to be included as a custom claim
     * @return a compact, URL-safe JWT string
     */
    public String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Retrieves the username (subject) from a given JWT.
     * Acts as a specialized getter for the token's subject claim.
     *
     * @param token the JWT string
     * @return the username contained within the token
     */
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    /**
     * Validates a JWT by checking its signature and expiration status.
     *
     * @param token the JWT string to validate
     * @return true if the token is valid and authentic, false otherwise
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Parses the JWT to extract the entire body of claims.
     *
     * @param token the JWT string
     * @return the {@link Claims} object representing the token's payload
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token).getBody();
    }
}