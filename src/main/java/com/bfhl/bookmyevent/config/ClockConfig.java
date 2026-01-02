package com.bfhl.bookmyevent.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class ClockConfig {

    @Bean
    public Clock clockBean() {
        return Clock.systemDefaultZone();
    }

}
