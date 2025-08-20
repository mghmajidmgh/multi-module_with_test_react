package com.example.app.auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {



    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable() // allow H2 console
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/","/assets/**", "/index.html", "/auth/**", "/h2-console/**").permitAll() // public
                        .anyRequest().authenticated()
                )
                .headers(headers -> headers.frameOptions().disable()); // allow H2 frames

        return http.build();
    }
}

