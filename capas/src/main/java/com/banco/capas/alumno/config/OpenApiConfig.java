package com.banco.capas.alumno.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;


@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("banco Digital Factory - API de Alumnos")
                        .description("Microservicio reactivo para la gestión de alumnos desarrollado con Spring Boot 3.1.5 y WebFlux")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Digital Factory Team")
                                .email("digitalfactory@banco.com")
                                .url("https://banco.com"))
                        .license(new License()
                                .name("banco License")
                                .url("https://banco.com/license")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:7080")
                                .description("Servidor de desarrollo local"),
                        new Server()
                                .url("https://api-dev.banco.com")
                                .description("Servidor de desarrollo"),
                        new Server()
                                .url("https://api.banco.com")
                                .description("Servidor de producción")
                ));
    }
}
