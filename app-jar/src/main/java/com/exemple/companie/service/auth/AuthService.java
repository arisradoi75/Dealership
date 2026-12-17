package com.exemple.companie.service.auth;

import com.exemple.companie.domain.exception.ConflictException;
import com.exemple.companie.domain.exception.NotFoundException;
import com.exemple.companie.domain.user.RefreshToken;
import com.exemple.companie.domain.user.TypeUser;
import com.exemple.companie.domain.user.User;
import com.exemple.companie.domain.user.UserRepository;
import com.exemple.companie.service.security.JwtService;
import com.exemple.companie.service.security.UserPrincipal;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final AuthenticationManager authenticationManager;

    public AuthService(PasswordEncoder passwordEncoder, UserRepository userRepository, JwtService jwtService,
                       RefreshTokenService refreshTokenService, AuthenticationManager authenticationManager) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
        this.authenticationManager = authenticationManager;
    }

    public AuthResult register(String name, String username, String email, String password) {
        if (userRepository.existsByEmail(email)) {
            throw new ConflictException("Email is already used");
        }
        if (userRepository.existsByUsername(username)) {
            throw new ConflictException("Username is already used");
        }

        User user = userRepository.save(
                User.create(name, username, email, passwordEncoder.encode(password), TypeUser.USER));
        return authResultFor(user);
    }

    public AuthResult login(String email, String password) {
        // Dacă autentificarea eșuează, se aruncă o excepție (devine 401 în stratul web).
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found!"));
        return authResultFor(user);
    }

    public AuthResult refresh(String refreshTokenValue) {
        RefreshToken refreshToken = refreshTokenService.verifyRefreshToken(refreshTokenValue);
        User user = userRepository.findById(refreshToken.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found"));

        return new AuthResult(jwtService.generateToken(new UserPrincipal(user)),
                refreshToken.getToken(), user.getName(), user.getEmail());
    }

    private AuthResult authResultFor(User user) {
        String accessToken = jwtService.generateToken(new UserPrincipal(user));
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);
        return new AuthResult(accessToken, refreshToken.getToken(), user.getName(), user.getEmail());
    }
}
