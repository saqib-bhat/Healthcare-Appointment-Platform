package com.healthcare.config;

import com.healthcare.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService
            customUserDetailsService;

    private final PasswordEncoder
            passwordEncoder;



    public SecurityConfig(
            CustomUserDetailsService customUserDetailsService,
            PasswordEncoder passwordEncoder
             ) {

        this.customUserDetailsService =
                customUserDetailsService;

        this.passwordEncoder =
                passwordEncoder;

    }
    @Bean
    public AuthenticationManager
    authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration
                .getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain
    securityFilterChain(
            HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth ->
                        auth.anyRequest()
                                .permitAll());

        return http.build();
    }
}

//                        .requestMatchers(
//                                "/",
//                                "/css/**",
//                                "/js/**",
//                                "/images/**")
//                        .permitAll()
//
//                        .requestMatchers(
//                                "/api/auth/**")
//                        .permitAll()
//
//                        .requestMatchers(
//                                "/api/admin/**")
//                        .hasRole("ADMIN")

//
//                        .requestMatchers(
//                                "/api/doctors/**")
//                        .hasAnyRole("ADMIN", "DOCTOR")
//
//                        .requestMatchers(
//                                "/api/patients/**")
//                        .hasAnyRole("ADMIN", "PATIENT")
//
//                        .anyRequest()
//                        .authenticated());
