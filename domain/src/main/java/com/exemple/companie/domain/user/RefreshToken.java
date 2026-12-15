package com.exemple.companie.domain.user;

import com.exemple.companie.domain.DDD;
import java.time.Instant;

// Agregat propriu, legat de utilizator doar prin id (înainte avea un obiect User întreg în el).
@DDD.Aggregate
public class RefreshToken {

    private Integer id;
    private String token;
    private Instant expirationTime;
    private Integer userId;

    // Cerut de Hibernate. Codul nostru nu-l folosește.
    protected RefreshToken() {
    }

    public static RefreshToken issueFor(Integer userId, String token, Instant expirationTime) {
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.userId = userId;
        refreshToken.token = token;
        refreshToken.expirationTime = expirationTime;
        return refreshToken;
    }

    // Înlocuiește un token expirat, păstrând același rând din baza de date.
    public void renew(String newToken, Instant newExpirationTime) {
        this.token = newToken;
        this.expirationTime = newExpirationTime;
    }

    public boolean isExpiredAt(Instant moment) {
        return expirationTime.isBefore(moment);
    }

    public Integer getId() {
        return id;
    }

    public String getToken() {
        return token;
    }

    public Instant getExpirationTime() {
        return expirationTime;
    }

    public Integer getUserId() {
        return userId;
    }
}
