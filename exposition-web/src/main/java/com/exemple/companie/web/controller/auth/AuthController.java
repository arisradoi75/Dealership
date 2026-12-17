package com.exemple.companie.web.controller.auth;

import com.exemple.companie.service.auth.AuthResult;
import com.exemple.companie.service.auth.AuthService;
import com.exemple.companie.web.dto.auth.AuthResponse;
import com.exemple.companie.web.dto.auth.LoginRequest;
import com.exemple.companie.web.dto.auth.RefreshTokenRequest;
import com.exemple.companie.web.dto.auth.RegisterRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Controllerul doar primește cererea, o dă mai departe și transformă rezultatul în JSON. Nicio regulă aici.
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return toResponse(authService.register(
                request.getName(), request.getUsername(), request.getEmail(), request.getPassword()));
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return toResponse(authService.login(request.getEmail(), request.getPassword()));
    }

    @PostMapping("/refresh")
    public AuthResponse refreshToken(@RequestBody RefreshTokenRequest request) {
        return toResponse(authService.refresh(request.getRefreshToken()));
    }

    private AuthResponse toResponse(AuthResult result) {
        return AuthResponse.builder()
                .accessToken(result.accessToken())
                .refreshToken(result.refreshToken())
                .name(result.name())
                .email(result.email())
                .build();
    }
}
