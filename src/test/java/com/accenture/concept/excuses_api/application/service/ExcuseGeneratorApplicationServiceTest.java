package com.accenture.concept.excuses_api.application.service;

import com.accenture.concept.excuses_api.application.dto.GeneratedExcuseDTO;
import com.accenture.concept.excuses_api.application.dto.LawDTO;
import com.accenture.concept.excuses_api.application.dto.MemeDTO;
import com.accenture.concept.excuses_api.domain.model.GeneratedExcuse;
import com.accenture.concept.excuses_api.domain.model.Law;
import com.accenture.concept.excuses_api.domain.model.Meme;
import com.accenture.concept.excuses_api.domain.service.ExcuseGeneratorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ExcuseGeneratorApplicationService - Tests")
class ExcuseGeneratorApplicationServiceTest {

    @Mock
    private ExcuseGeneratorService generatorService;

    private ExcuseGeneratorApplicationService applicationService;

    @BeforeEach
    void setUp() {
        applicationService = new ExcuseGeneratorApplicationService(generatorService);
    }

    private GeneratedExcuse createGeneratedExcuse(String role, long seed) {
        GeneratedExcuse excuse = new GeneratedExcuse();
        excuse.setContexto("Test contexto");
        excuse.setCausa("Test causa");
        excuse.setConsecuencia("Test consecuencia");
        excuse.setRecomendacion("Test recomendacion");
        excuse.setRole(role);
        excuse.setSeed(seed);
        return excuse;
    }

    @Test
    @DisplayName("Debe generar una excusa simple")
    void testGenerateSimpleExcuse() {
        // Arrange
        GeneratedExcuse excuse = createGeneratedExcuse("dev", 12345L);
        when(generatorService.generateSimpleExcuse(anyString())).thenReturn(excuse);

        // Act
        GeneratedExcuseDTO result = applicationService.generateSimpleExcuse("dev");

        // Assert
        assertNotNull(result);
        assertEquals("Test contexto", result.getContexto());
        assertEquals("Test causa", result.getCausa());
        assertEquals("dev", result.getRole());
        verify(generatorService).generateSimpleExcuse("dev");
    }

    @Test
    @DisplayName("Debe generar una excusa simple con seed")
    void testGenerateSimpleExcuseWithSeed() {
        // Arrange
        GeneratedExcuse excuse = createGeneratedExcuse("dev", 54321L);
        when(generatorService.generateSimpleExcuse(anyString(), anyLong())).thenReturn(excuse);

        // Act
        GeneratedExcuseDTO result = applicationService.generateSimpleExcuse("dev", 54321L);

        // Assert
        assertNotNull(result);
        assertEquals(54321L, result.getSeed());
        verify(generatorService).generateSimpleExcuse("dev", 54321L);
    }

    @Test
    @DisplayName("Debe generar una excusa con meme")
    void testGenerateExcuseWithMeme() {
        // Arrange
        GeneratedExcuse excuse = createGeneratedExcuse("dev", 12345L);
        Meme meme = new Meme();
        meme.setId(1L);
        meme.setText("Meme text");
        meme.setRole("dev");
        meme.setActive(true);
        excuse.setMeme(meme);

        when(generatorService.generateExcuseWithMeme(anyString())).thenReturn(excuse);

        // Act
        GeneratedExcuseDTO result = applicationService.generateExcuseWithMeme("dev");

        // Assert
        assertNotNull(result);
        assertNotNull(result.getMeme());
        assertEquals("Meme text", result.getMeme().getText());
        verify(generatorService).generateExcuseWithMeme("dev");
    }

    @Test
    @DisplayName("Debe generar una excusa con meme y seed")
    void testGenerateExcuseWithMemeAndSeed() {
        // Arrange
        GeneratedExcuse excuse = createGeneratedExcuse("qa", 99999L);
        Meme meme = new Meme();
        meme.setId(2L);
        meme.setText("Meme QA");
        meme.setRole("qa");
        meme.setActive(true);
        excuse.setMeme(meme);

        when(generatorService.generateExcuseWithMeme(anyString(), anyLong())).thenReturn(excuse);

        // Act
        GeneratedExcuseDTO result = applicationService.generateExcuseWithMeme("qa", 99999L);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getMeme());
        assertEquals(99999L, result.getSeed());
        verify(generatorService).generateExcuseWithMeme("qa", 99999L);
    }

    @Test
    @DisplayName("Debe generar una excusa con ley")
    void testGenerateExcuseWithLaw() {
        // Arrange
        GeneratedExcuse excuse = createGeneratedExcuse("dev", 12345L);
        Law law = new Law();
        law.setId(1L);
        law.setSource("Murphy");
        law.setText("If something can go wrong...");
        law.setRole("dev");
        law.setActive(true);
        excuse.setLaw(law);

        when(generatorService.generateExcuseWithLaw(anyString())).thenReturn(excuse);

        // Act
        GeneratedExcuseDTO result = applicationService.generateExcuseWithLaw("dev");

        // Assert
        assertNotNull(result);
        assertNotNull(result.getLaw());
        assertEquals("Murphy", result.getLaw().getSource());
        verify(generatorService).generateExcuseWithLaw("dev");
    }

    @Test
    @DisplayName("Debe generar una excusa con ley y seed")
    void testGenerateExcuseWithLawAndSeed() {
        // Arrange
        GeneratedExcuse excuse = createGeneratedExcuse("backend", 77777L);
        Law law = new Law();
        law.setId(2L);
        law.setSource("Parkinson");
        law.setText("Work expands...");
        law.setRole("backend");
        law.setActive(true);
        excuse.setLaw(law);

        when(generatorService.generateExcuseWithLaw(anyString(), anyLong())).thenReturn(excuse);

        // Act
        GeneratedExcuseDTO result = applicationService.generateExcuseWithLaw("backend", 77777L);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getLaw());
        assertEquals(77777L, result.getSeed());
        verify(generatorService).generateExcuseWithLaw("backend", 77777L);
    }

    @Test
    @DisplayName("Debe generar una excusa ULTRA")
    void testGenerateUltraExcuse() {
        // Arrange
        GeneratedExcuse excuse = createGeneratedExcuse("dev", 12345L);
        Meme meme = new Meme();
        meme.setId(1L);
        meme.setText("Meme");
        meme.setRole("dev");
        meme.setActive(true);
        Law law = new Law();
        law.setId(1L);
        law.setSource("Murphy");
        law.setText("Law");
        law.setRole("dev");
        law.setActive(true);
        excuse.setMeme(meme);
        excuse.setLaw(law);

        when(generatorService.generateUltraExcuse(anyString())).thenReturn(excuse);

        // Act
        GeneratedExcuseDTO result = applicationService.generateUltraExcuse("dev");

        // Assert
        assertNotNull(result);
        assertNotNull(result.getMeme());
        assertNotNull(result.getLaw());
        verify(generatorService).generateUltraExcuse("dev");
    }

    @Test
    @DisplayName("Debe generar una excusa ULTRA con seed")
    void testGenerateUltraExcuseWithSeed() {
        // Arrange
        GeneratedExcuse excuse = createGeneratedExcuse("qa", 55555L);
        Meme meme = new Meme();
        meme.setId(2L);
        meme.setText("Meme QA");
        meme.setRole("qa");
        meme.setActive(true);
        Law law = new Law();
        law.setId(2L);
        law.setSource("Murphy");
        law.setText("Law");
        law.setRole("qa");
        law.setActive(true);
        excuse.setMeme(meme);
        excuse.setLaw(law);

        when(generatorService.generateUltraExcuse(anyString(), anyLong())).thenReturn(excuse);

        // Act
        GeneratedExcuseDTO result = applicationService.generateUltraExcuse("qa", 55555L);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getMeme());
        assertNotNull(result.getLaw());
        assertEquals(55555L, result.getSeed());
        verify(generatorService).generateUltraExcuse("qa", 55555L);
    }

    @Test
    @DisplayName("Debe obtener la excusa del día")
    void testGetDailyExcuse() {
        // Arrange
        GeneratedExcuse excuse = createGeneratedExcuse("dev", System.currentTimeMillis());
        Meme meme = new Meme();
        meme.setId(1L);
        meme.setText("Daily meme");
        meme.setRole("dev");
        meme.setActive(true);
        Law law = new Law();
        law.setId(1L);
        law.setSource("Daily law");
        law.setText("Daily law text");
        law.setRole("dev");
        law.setActive(true);
        excuse.setMeme(meme);
        excuse.setLaw(law);

        when(generatorService.getDailyExcuse(anyString())).thenReturn(excuse);

        // Act
        GeneratedExcuseDTO result = applicationService.getDailyExcuse("dev");

        // Assert
        assertNotNull(result);
        assertNotNull(result.getMeme());
        assertNotNull(result.getLaw());
        verify(generatorService).getDailyExcuse("dev");
    }

    @Test
    @DisplayName("Debe obtener la ley del día")
    void testGetDailyLaw() {
        // Arrange
        Law law = new Law();
        law.setId(1L);
        law.setSource("Murphy");
        law.setText("Daily law");
        law.setRole("dev");
        law.setActive(true);

        when(generatorService.getDailyLaw(anyString())).thenReturn(law);

        // Act
        LawDTO result = applicationService.getDailyLaw("dev");

        // Assert
        assertNotNull(result);
        assertEquals("Murphy", result.getSource());
        assertEquals("Daily law", result.getText());
        verify(generatorService).getDailyLaw("dev");
    }

    @Test
    @DisplayName("Debe retornar null cuando no hay ley del día")
    void testGetDailyLawNull() {
        // Arrange
        when(generatorService.getDailyLaw(anyString())).thenReturn(null);

        // Act
        LawDTO result = applicationService.getDailyLaw("dev");

        // Assert
        assertNull(result);
        verify(generatorService).getDailyLaw("dev");
    }

    @Test
    @DisplayName("Debe obtener el meme del día")
    void testGetDailyMeme() {
        // Arrange
        Meme meme = new Meme();
        meme.setId(1L);
        meme.setText("Daily meme");
        meme.setRole("dev");
        meme.setActive(true);

        when(generatorService.getDailyMeme(anyString())).thenReturn(meme);

        // Act
        MemeDTO result = applicationService.getDailyMeme("dev");

        // Assert
        assertNotNull(result);
        assertEquals("Daily meme", result.getText());
        verify(generatorService).getDailyMeme("dev");
    }

    @Test
    @DisplayName("Debe retornar null cuando no hay meme del día")
    void testGetDailyMemeNull() {
        // Arrange
        when(generatorService.getDailyMeme(anyString())).thenReturn(null);

        // Act
        MemeDTO result = applicationService.getDailyMeme("dev");

        // Assert
        assertNull(result);
        verify(generatorService).getDailyMeme("dev");
    }
}
