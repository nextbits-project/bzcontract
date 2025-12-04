package com.service.titan.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebSecurityConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOriginPatterns("*") // sabhi domains allowed
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS") // sabhi methods allowed
                        .allowedHeaders("*") // sabhi headers allowed
                        .allowCredentials(true); // credentials (cookies etc.) allow kare
            }
        };
    }
}
