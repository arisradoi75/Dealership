package com.exemple.companie.auth.config;

import com.exemple.companie.auth.entities.TypeUser;
import com.exemple.companie.auth.entities.User;
import com.exemple.companie.auth.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// Creează un cont ADMIN la pornire, doar dacă admin.email și admin.password sunt configurate.
@Component
public class AdminSeeder implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final String email;
    private final String password;

    public AdminSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder,
                       @Value("${admin.email:}") String email,
                       @Value("${admin.password:}") String password) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.email = email;
        this.password = password;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (email.isBlank() || password.isBlank() || userRepository.existsByEmail(email)) {
            return;
        }
        userRepository.save(User.builder()
                .name("Admin")
                .username("admin")
                .email(email)
                .password(passwordEncoder.encode(password))
                .type(TypeUser.ADMIN)
                .build());
    }
}
