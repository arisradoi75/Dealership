package com.exemple.companie.service.auth;

import com.exemple.companie.domain.exception.UnauthorizedException;
import com.exemple.companie.domain.user.RefreshToken;
import com.exemple.companie.domain.user.RefreshTokenRepository;
import com.exemple.companie.domain.user.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final long refreshExpirationMs;

    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository,
                               @Value("${jwt.refresh-expiration-ms}") long refreshExpirationMs) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.refreshExpirationMs = refreshExpirationMs;
    }

    // Returnează refresh token-ul utilizatorului; îl creează dacă lipsește și îl reînnoiește dacă a expirat.
    @Transactional
    public RefreshToken createRefreshToken(User user) {
        Instant now = Instant.now();
        Instant expiration = now.plusMillis(refreshExpirationMs);

        RefreshToken refreshToken = refreshTokenRepository.findByUserId(user.getId()).orElse(null);
        if (refreshToken == null) {
            refreshToken = RefreshToken.issueFor(user.getId(), UUID.randomUUID().toString(), expiration);
        } else if (refreshToken.isExpiredAt(now)) {
            refreshToken.renew(UUID.randomUUID().toString(), expiration);
        } else {
            return refreshToken;
        }
        return refreshTokenRepository.save(refreshToken);
    }

    // Fără @Transactional: ștergerea token-ului expirat trebuie să rămână chiar dacă aruncăm excepția.
    public RefreshToken verifyRefreshToken(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new UnauthorizedException("Refresh token not found"));

        if (refreshToken.isExpiredAt(Instant.now())) {
            refreshTokenRepository.delete(refreshToken);
            throw new UnauthorizedException("Refresh token expired");
        }
        return refreshToken;
    }
}
