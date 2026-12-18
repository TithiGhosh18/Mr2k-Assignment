package com.assignment.backend.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.List;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthProperties authProperties;
    private final JwtEncoder jwtEncoder;

    public AuthService(AuthProperties authProperties, JwtEncoder jwtEncoder) {
        this.authProperties = authProperties;
        this.jwtEncoder = jwtEncoder;
    }

    public TokenResponse createToken(LoginRequest request) {
        String role;
        if (matches(request.username(), request.password(), authProperties.adminUsername(), authProperties.adminPassword())) {
            role = "ADMIN";
        } else if (matches(request.username(), request.password(), authProperties.userUsername(), authProperties.userPassword())) {
            role = "USER";
        } else {
            throw new BadCredentialsException("Invalid username or password");
        }

        Instant now = Instant.now();
        Instant expiresAt = now.plusSeconds(authProperties.tokenTtlMinutes() * 60);
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("employee-management-api")
                .subject(request.username())
                .issuedAt(now)
                .expiresAt(expiresAt)
                .claim("roles", List.of(role))
                .build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS256).build(), claims)).getTokenValue();
        return new TokenResponse(token, "Bearer", expiresAt.getEpochSecond() - now.getEpochSecond());
    }

    private boolean matches(String username, String password, String expectedUsername, String expectedPassword) {
        return username.equals(expectedUsername) && MessageDigest.isEqual(
                password.getBytes(StandardCharsets.UTF_8), expectedPassword.getBytes(StandardCharsets.UTF_8));
    }
}
