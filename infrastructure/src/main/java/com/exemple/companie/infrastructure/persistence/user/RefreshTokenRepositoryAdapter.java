package com.exemple.companie.infrastructure.persistence.user;

import com.exemple.companie.domain.user.RefreshToken;
import com.exemple.companie.domain.user.RefreshTokenRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
class RefreshTokenRepositoryAdapter implements RefreshTokenRepository {

    private final JpaRefreshTokenRepository jpa;

    RefreshTokenRepositoryAdapter(JpaRefreshTokenRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public RefreshToken save(RefreshToken refreshToken) {
        return jpa.save(refreshToken);
    }

    @Override
    public void delete(RefreshToken refreshToken) {
        jpa.delete(refreshToken);
    }

    @Override
    public Optional<RefreshToken> findByToken(String token) {
        return jpa.findByToken(token);
    }

    @Override
    public Optional<RefreshToken> findByUserId(Integer userId) {
        return jpa.findByUserId(userId);
    }
}
