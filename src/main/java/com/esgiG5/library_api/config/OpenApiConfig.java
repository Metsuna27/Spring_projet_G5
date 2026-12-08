package com.esgiG5.library_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI libraryOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Library API - ESGI G5")
                        .version("1.0.0")
                        .description(
                                "REST API for managing library categories and books."
                        )
                        .contact(new Contact()
                                .name("ESGI - Groupe 5")
                        )
                );
    }
}