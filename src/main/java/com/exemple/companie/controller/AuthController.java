package com.exemple.companie.controller;

import com.exemple.companie.auth.entities.RefreshToken;
import com.exemple.companie.auth.entities.User;
import com.exemple.companie.auth.services.AuthService;
import com.exemple.companie.auth.services.JwtService;
import com.exemple.companie.auth.services.RefreshTokenService;
import com.exemple.companie.auth.utils.AuthResponse;
import com.exemple.companie.auth.utils.LoginRequest;
import com.exemple.companie.auth.utils.RefreshTokenRequest;
import com.exemple.companie.auth.utils.RegisterRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;
    private final RefreshTokenService refreshTokenService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, RefreshTokenService refreshTokenService, JwtService jwtService) {
        this.authService = authService;
        this.refreshTokenService = refreshTokenService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse>register(@RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.ok(authService.register(registerRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse>login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse>refreshToken(@RequestBody RefreshTokenRequest refreshTokenRequest) {
        RefreshToken refresgToken = refreshTokenService.verifyRefreshToken(refreshTokenRequest.getRefreshToken());
        User user = refresgToken.getUser();

        String accesToken = jwtService.generateToken(user);

        return ResponseEntity.ok(AuthResponse.builder()
                .accessToken(accesToken)
                .refreshToken(refresgToken.getRefreshToken())
                .build());
    }

}
