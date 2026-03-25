package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;
@Configuration
@EnableWebSecurity
public class Csesecurityconfig {
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF for simplicity
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/home").permitAll() // Permit all access to /auth/welcome
                .requestMatchers("/cse").authenticated() // Require authentication for /auth/user/**
                
            )
            .oauth2Login(withDefaults())
            
            
            .formLogin(withDefaults()); // Enable form-based login
        return http.build();
    }
}
