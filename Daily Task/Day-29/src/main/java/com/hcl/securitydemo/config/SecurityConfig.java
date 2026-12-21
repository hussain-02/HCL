
package com.hcl.securitydemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    // 1. Password encoder
    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    // 2. User details service
    @Bean
    public UserDetailsService userDetailsService(
            PasswordEncoder passwordEncoder) {

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("Admin@123"))
                .roles("ADMIN")
                .build();

        UserDetails operator = User.builder()
                .username("operator")
                .password(passwordEncoder.encode("Operator@123"))
                .roles("OPERATOR")
                .build();

        UserDetails passenger = User.builder()
                .username("passenger")
                .password(passwordEncoder.encode("Passenger@123"))
                .roles("PASSENGER")
                .build();

        return new InMemoryUserDetailsManager(
                admin,
                operator,
                passenger
        );
    }

    // 3. Security filter chain
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http

            // This exercise uses a stateless REST API.
            // CSRF is disabled for this specific API-only setup.
            .csrf(csrf -> csrf.disable())

            // No HTTP session is used to retain authentication.
            .sessionManagement(session ->
                    session.sessionCreationPolicy(
                            SessionCreationPolicy.STATELESS
                    )
            )

            // Authorization rules
            .authorizeHttpRequests(auth -> auth

                    // Public endpoint
                    .requestMatchers(
                            HttpMethod.GET,
                            "/api/v1/buses"
                    ).permitAll()

                    // Admin and operator can create buses
                    .requestMatchers(
                            HttpMethod.POST,
                            "/api/v1/buses"
                    ).hasAnyRole("ADMIN", "OPERATOR")

                    // Only admin can delete buses
                    .requestMatchers(
                            HttpMethod.DELETE,
                            "/api/v1/buses/**"
                    ).hasRole("ADMIN")

                    // Only admin can access admin dashboard
                    .requestMatchers(
                            "/api/v1/admin/**"
                    ).hasRole("ADMIN")

                    // Authenticated users can access bookings
                    .requestMatchers(
                            "/api/v1/bookings/**"
                    ).hasAnyRole("ADMIN", "OPERATOR", "PASSENGER")

                    // Authenticated users can access profile
                    .requestMatchers(
                            "/api/v1/profile"
                    ).authenticated()

                    // Deny any other request
                    .anyRequest().denyAll()
            )

            // HTTP Basic authentication
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
