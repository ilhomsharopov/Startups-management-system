package com.diploma.startupplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Startup Management Platform - Diploma Project.
 * <p>
 * Startup loyihalarni g'oyadan miqyoslashgacha bo'lgan butun hayot aylanishida
 * boshqaradigan, ekosistemaning barcha ishtirokchilarini (ta'sischilar,
 * investorlar, mentorlar) birlashtiradigan yagona raqamli ekotizim.
 */
@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
@EnableScheduling
public class StartupPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(StartupPlatformApplication.class, args);
    }
}
