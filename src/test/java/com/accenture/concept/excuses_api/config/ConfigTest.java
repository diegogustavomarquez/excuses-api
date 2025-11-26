package com.accenture.concept.excuses_api.config;

import com.accenture.concept.excuses_api.domain.service.ExcuseGeneratorService;
import com.accenture.concept.excuses_api.domain.service.ExcuseService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@DisplayName("HexagonalConfig - Tests")
class ConfigTest {

    @Autowired(required = false)
    private HexagonalConfig hexagonalConfig;

    @Autowired(required = false)
    private ExcuseService excuseService;

    @Autowired(required = false)
    private ExcuseGeneratorService generatorService;

    @Autowired(required = false)
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("HexagonalConfig debe estar configurado")
    void testHexagonalConfigExists() {
        assertNotNull(hexagonalConfig);
    }

    @Test
    @DisplayName("ExcuseService bean debe estar creado")
    void testExcuseServiceBeanExists() {
        assertNotNull(excuseService);
    }

    @Test
    @DisplayName("ExcuseGeneratorService bean debe estar creado")
    void testGeneratorServiceBeanExists() {
        assertNotNull(generatorService);
    }

    @Test
    @DisplayName("ObjectMapper bean debe estar creado")
    void testObjectMapperBeanExists() {
        assertNotNull(objectMapper);
    }
}
