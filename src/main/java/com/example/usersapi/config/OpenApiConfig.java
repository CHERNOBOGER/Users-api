package com.example.usersapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI usersOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Users REST API")
                        .description("Пример Spring Boot REST API для управления пользователями (in-memory storage).")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Intersubjecmals Dev Team")
                                .email("support@example.com")));
    }
}
