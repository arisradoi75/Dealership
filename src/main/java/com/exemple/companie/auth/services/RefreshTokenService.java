package com.exemple.companie.auth.services;

import com.exemple.companie.auth.entities.RefreshToken;
import com.exemple.companie.auth.entities.User;
import com.exemple.companie.auth.repositories.RefreshTokenRepository;
import com.exemple.companie.auth.repositories.UserRepository;
import com.exemple.companie.exception.ApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;


// @Service marchează clasa ca fiind un serviciu Spring.
@Service
public class RefreshTokenService {

    // Repository pentru accesul la datele utilizatorilor.
    private final UserRepository userRepository;

    // Repository pentru accesul la datele refresh token-urilor.
    private final RefreshTokenRepository refreshTokenRepository;

    private final long refreshExpirationMs;

    // Constructor pentru injectarea dependențelor.
    public RefreshTokenService(UserRepository userRepository,
                               RefreshTokenRepository refreshTokenRepository,
                               @Value("${jwt.refresh-expiration-ms}") long refreshExpirationMs) {
        this.userRepository = userRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.refreshExpirationMs = refreshExpirationMs;
    }

    // Returnează refresh token-ul utilizatorului; îl creează dacă lipsește și îl reînnoiește dacă a expirat.
    public RefreshToken createRefreshToken(String username) {
        // Caută utilizatorul după email (care este folosit ca username).
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email : " + username));

        RefreshToken refreshToken = user.getRefreshToken();
        Instant expiration = Instant.now().plusMillis(refreshExpirationMs);

        if (refreshToken == null) {
            refreshToken = RefreshToken.builder()
                    .refreshToken(UUID.randomUUID().toString())
                    .expirationTime(expiration)
                    .user(user)
                    .build();
        } else if (refreshToken.getExpirationTime().isBefore(Instant.now())) {
            refreshToken.renew(UUID.randomUUID().toString(), expiration);
        } else {
            return refreshToken;
        }

        return refreshTokenRepository.save(refreshToken);
    }

    // Verifică validitatea unui refresh token.
    public RefreshToken verifyRefreshToken(String refreshToken) {
        // Caută token-ul în baza de date după valoarea sa.
        RefreshToken refToken = refreshTokenRepository.findByRefreshToken(refreshToken)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Refresh token not found"));

        // Verifică dacă token-ul a expirat.
        if (refToken.getExpirationTime().compareTo(Instant.now()) < 0) {
            // Dacă a expirat, îl șterge din baza de date.
            refreshTokenRepository.delete(refToken);
            // Aruncă o excepție pentru a informa clientul.
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Refresh token expired");
        }

        // Dacă token-ul este valid, îl returnează.
        return refToken;
    }
}
