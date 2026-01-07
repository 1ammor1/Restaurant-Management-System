package com.example.restaurant.security;

import com.example.restaurant.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService service;
    private final JwtRequestFilter filter;

    public SecurityConfig(CustomUserDetailsService service, JwtRequestFilter filter) {
        this.service = service;
        this.filter = filter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        // Read endpoints for both USER and ADMIN (must come first)
                        .requestMatchers("/api/chefs/all").hasAnyRole("ADMIN", "USER")
                        .requestMatchers("/api/contact-info/all").hasAnyRole("ADMIN", "USER")
                        .requestMatchers("/api/categories/all").hasAnyRole("ADMIN", "USER")
                        .requestMatchers("/api/categories/one/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers("/api/products/all").hasAnyRole("ADMIN", "USER")
                        .requestMatchers("/api/products/one/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers("/api/products/search").hasAnyRole("ADMIN", "USER")
                        .requestMatchers("/api/products/category/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers("/api/orders/reset-counter").hasRole("ADMIN")
                        .requestMatchers("/api/orders/**").hasAnyRole("ADMIN", "USER")
                        // Write endpoints - ADMIN only
                        .requestMatchers("/api/categories/**").hasRole("ADMIN")
                        .requestMatchers("/api/chefs/**").hasRole("ADMIN")
                        .requestMatchers("/api/contact-info/**").hasRole("ADMIN")
                        .requestMatchers("/api/products/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}

