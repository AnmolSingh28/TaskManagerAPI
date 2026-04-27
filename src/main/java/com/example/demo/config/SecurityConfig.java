package com.example.demo.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;



// THESE ARE THE RULES OF THE CLUB THAT THE  BOUNCER MUST FOLLOW
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter; // THE JWT FILTER IE THE BOUNCER INJECTIONS
    private final UserDetailsService userDetailsService;// USER LOADER INJECTIONS

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // JWT== NO COOKIES HENCE NO CSRF HENCE DISABLE IT
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()// ACCESS RULES LIKE API/AUTH/LOGIN WILL BE NEEDED
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**"
                        ).permitAll()
                        .anyRequest().authenticated() //EVERY ENDPOINT NEEDS THIS VALID JWT TOKEN
                )
                .sessionManagement(session -> session // A STATELESS PRINCIPLE DONT SAVE USER STATE ON SERVER (NO SESSION CREATION)
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS) //EACH REQ MUST PROVE ITS OWN IDENTITY
                )  
                .authenticationProvider(authenticationProvider()) //PLUGS IN BOUNCER
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class); // THIS MEANS RUN THIS BOUNCER BEFORE SPRING KA DEFAULT BOUNCER

        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() { //SPRING KA DEFAULT AUTH USED ONLY FOR LOGIN
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(new BCryptPasswordEncoder());
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) // THIS IS USED TO CALLED BY AUTHSERVICE AND IT CHECKS THE LOGIN EMAIL AND PASSWD BY SUER TO VALIDATE THEM
            throws Exception {
        return config.getAuthenticationManager();
    }
}