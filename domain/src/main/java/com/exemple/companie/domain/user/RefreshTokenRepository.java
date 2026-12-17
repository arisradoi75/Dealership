package com.exemple.companie.domain.user;

import com.exemple.companie.domain.DDD;
import java.util.Optional;

@DDD.Repository
public interface RefreshTokenRepository {

    RefreshToken save(RefreshToken refreshToken);

    void delete(RefreshToken refreshToken);

    Optional<RefreshToken> findByToken(String token);

    Optional<RefreshToken> findByUserId(Integer userId);
}
