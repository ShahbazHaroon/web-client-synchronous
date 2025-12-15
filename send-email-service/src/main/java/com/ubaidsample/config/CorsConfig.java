package com.ubaidsample.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                // Allow CORS on all paths
                registry.addMapping("/**")
                        // Replace with Angular app's URL
                        //.allowedOrigins("*")
                        .allowedOrigins(
                                "http://localhost:4200"
                        )
                        //.allowedOriginPatterns("http://*.example.com", "https://*.example.com")
                        // Allowed HTTP methods
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        // Allow all headers
                        .allowedHeaders("*")
                        // Enable credentials (cookies, authorization headers, etc.)
                        .allowCredentials(true)
                        // Cache pre-flight response for 1 hour
                        .maxAge(3600);
            }
        };
    }
}