package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Hachage ultra-sécurisé
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. Désactivation du CSRF (nécessaire pour les APIs sans état)
                .csrf(csrf -> csrf.disable())

                // 2. Gestion des permissions
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/demandes/envoyer").permitAll() // Tout le monde peut envoyer un dossier
                        .requestMatchers("/images/**").permitAll() // On laisse l'accès aux images pour le moment (on verrouillera plus tard)
                        .requestMatchers("/api/demandes/liste").hasRole("ADMIN") // Réservé au banquier
                        .anyRequest().authenticated() // Tout le reste demande une connexion
                )

                // 3. Mode de connexion (Authentification de base pour les tests)
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}