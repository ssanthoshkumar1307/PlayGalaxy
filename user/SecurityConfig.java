package com.playgalaxy.user;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Allows POST, PUT, DELETE from Postman
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/users/**").permitAll() // No password needed for /api/users
                .anyRequest().authenticated()
            );
        return http.build();
    }
}
