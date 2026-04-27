package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

// CONVERTS A PASSWORD LIKE ABCDEF----->USDHSBSM46565mjldm SOMETHING WHICH U CANT UNDERSTAND AND STORE THE PASWD IN THIS FORMAT IN DB
@Configuration
public class AppConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}