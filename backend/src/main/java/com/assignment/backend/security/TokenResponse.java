package com.assignment.backend.security;

public record TokenResponse(String accessToken, String tokenType, long expiresIn) {
}
