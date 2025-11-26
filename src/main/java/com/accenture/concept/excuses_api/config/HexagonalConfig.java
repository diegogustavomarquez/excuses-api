package com.accenture.concept.excuses_api.config;

import com.accenture.concept.excuses_api.domain.port.*;
import com.accenture.concept.excuses_api.domain.service.ExcuseGeneratorService;
import com.accenture.concept.excuses_api.domain.service.ExcuseService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de la arquitectura hexagonal.
 * Define los beans de dominio y sus dependencias.
 */
@Configuration
public class HexagonalConfig {
    
    @Bean
    public ExcuseService excuseService(ExcuseRepositoryPort excuseRepositoryPort) {
        return new ExcuseService(excuseRepositoryPort);
    }
    
    @Bean
    public ExcuseGeneratorService excuseGeneratorService(
            ExcuseFragmentRepositoryPort fragmentRepository,
            LawRepositoryPort lawRepository,
            MemeRepositoryPort memeRepository) {
        return new ExcuseGeneratorService(fragmentRepository, lawRepository, memeRepository);
    }
    
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
}

