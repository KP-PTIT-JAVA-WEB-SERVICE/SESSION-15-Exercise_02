package com.globalconnect.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http) throws Exception {

        http

                // REST API dùng token => không dùng CSRF mặc định
                .csrf(AbstractHttpConfigurer::disable)

                // Tắt form login mặc định
                .formLogin(AbstractHttpConfigurer::disable)

                // Tắt HTTP Basic
                .httpBasic(AbstractHttpConfigurer::disable)

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/api/auth/register",
                                "/api/auth/login"
                        ).permitAll()

                        .requestMatchers(
                                "/api/**"
                        ).authenticated()

                        .anyRequest()
                        .denyAll()
                );

        return http.build();
    }
}