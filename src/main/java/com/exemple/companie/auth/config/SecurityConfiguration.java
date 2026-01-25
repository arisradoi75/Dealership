package com.exemple.companie.auth.config;

import com.exemple.companie.auth.services.AuthFilterService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

// @Configuration indică o clasă de configurare Spring.
@Configuration
// @RequiredArgsConstructor generează constructorul pentru câmpurile finale.
@RequiredArgsConstructor
// @EnableMethodSecurity activează securitatea la nivel de metodă (ex: @PreAuthorize).
@EnableMethodSecurity
// @EnableWebSecurity activează suportul pentru securitatea web în Spring Security.
@EnableWebSecurity
public class SecurityConfiguration {

    // Filtrul nostru personalizat pentru autentificarea JWT.
    private final AuthFilterService authFilterService;
    // Provider-ul de autentificare definit în ApplicationConfig.
    private final AuthenticationProvider authenticationProvider;

    // Definește lanțul de filtre de securitate (SecurityFilterChain).
    // Aici configurăm regulile de acces HTTP.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Dezactivăm protecția CSRF (Cross-Site Request Forgery) deoarece folosim token-uri JWT și sesiuni stateless.
                .csrf(AbstractHttpConfigurer::disable)
                
                // Configurăm autorizarea cererilor HTTP.
                .authorizeHttpRequests(auth -> auth
                        // Permitem accesul public (neautentificat) la endpoint-urile de autentificare.
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        // Permitem accesul public la endpoint-urile pentru resetarea parolei.
                        .requestMatchers("/forgotPassword/**").permitAll()
                        // Permitem accesul public la endpoint-urile pentru fișiere (dacă există).
                        .requestMatchers("/file/**").permitAll()
                        // Orice altă cerere necesită autentificare.
                        .anyRequest().authenticated())
                
                // Configurăm managementul sesiunilor.
                .sessionManagement(session -> session
                        // Setăm politica de creare a sesiunilor la STATELESS.
                        // Asta înseamnă că serverul nu va păstra starea sesiunii între cereri (fiecare cerere trebuie să fie autentificată, de obicei prin token).
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                
                // Setăm provider-ul de autentificare.
                .authenticationProvider(authenticationProvider)
                
                // Adăugăm filtrul nostru JWT (authFilterService) înainte de filtrul standard UsernamePasswordAuthenticationFilter.
                // Astfel, verificăm token-ul JWT înainte de a încerca autentificarea standard.
                .addFilterBefore(authFilterService, UsernamePasswordAuthenticationFilter.class);

        // Construim și returnăm lanțul de filtre.
        return http.build();
    }
}
