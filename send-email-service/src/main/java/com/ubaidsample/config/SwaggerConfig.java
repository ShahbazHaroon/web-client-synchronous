package com.ubaidsample.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Spring Boot Camunda Integration")
                        .version("1.0")
                        .description("Sample project for camunda integration")
                        .contact(new Contact()
                                .name("Muhammad Ubaid Ur Raheem")
                                .email("shahbazhrn@gmail.com")
                                .url("https://www.github.com/ShahbazHaroon")
                        )
                );
    }
}