package com.exemple.companie.service;

// Ce întoarce serviciul de autentificare; stratul web îl transformă în AuthResponse.
public record AuthResult(String accessToken, String refreshToken, String name, String email) {
}
