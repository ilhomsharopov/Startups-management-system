package com.diploma.startupplatform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Parollar uchun BCrypt encoder.
 *
 * <p>SecurityConfig'dan ajratilgan - circular dependency'ni oldini olish uchun.
 * AuthService va boshqa service'lar PasswordEncoder'ni bevosita inject qiladi,
 * SecurityConfig orqali emas.
 */
@Configuration
public class PasswordConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
