package com.banco.hexagonal.alumno.infrastructure.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;


@Configuration
@ConditionalOnProperty(name = "alumno.repository.type", havingValue = "persistence")
@EnableR2dbcRepositories(basePackages = "com.banco.digitalfactory.alumno.adapter.outbound.persistence.repository")
public class R2dbcConfig {
}