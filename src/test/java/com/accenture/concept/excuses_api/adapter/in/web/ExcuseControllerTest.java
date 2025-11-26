package com.accenture.concept.excuses_api.adapter.in.web;

import com.accenture.concept.excuses_api.application.dto.*;
import com.accenture.concept.excuses_api.application.service.ExcuseGeneratorApplicationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ExcuseController - Tests")
class ExcuseControllerTest {

    @Mock
    private ExcuseGeneratorApplicationService generatorService;

    private ExcuseController controller;

    @BeforeEach
    void setUp() {
        controller = new ExcuseController(generatorService);
    }

    @Test
    @DisplayName("Controller debe generar una excusa simple aleatoria")
    void testGetRandomExcuse() {
        // Arrange
        GeneratedExcuseDTO excuse = new GeneratedExcuseDTO(
                "Test contexto", "Test causa", "Test consecuencia",
                "Test recomendacion", null, null, "dev", 12345L);

        when(generatorService.generateSimpleExcuse(anyString())).thenReturn(excuse);

        // Act
        ResponseEntity<GeneratedExcuseDTO> response = controller.getRandomExcuse("dev");

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals("Test contexto", response.getBody().getContexto());
        verify(generatorService).generateSimpleExcuse(anyString());
    }

    @Test
    @DisplayName("Controller debe generar una excusa con meme")
    void testGetRandomExcuseWithMeme() {
        // Arrange
        MemeDTO meme = new MemeDTO(1L, "Meme text", "tag1", "dev", true);
        GeneratedExcuseDTO excuse = new GeneratedExcuseDTO(
                "Test contexto", "Test causa", "Test consecuencia",
                "Test recomendacion", meme, null, "dev", 12345L);

        when(generatorService.generateExcuseWithMeme(anyString())).thenReturn(excuse);

        // Act
        ResponseEntity<GeneratedExcuseDTO> response = controller.getRandomExcuseWithMeme("dev");

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getMeme());
        verify(generatorService).generateExcuseWithMeme(anyString());
    }

    @Test
    @DisplayName("Controller debe generar una excusa con ley")
    void testGetRandomExcuseWithLaw() {
        // Arrange
        LawDTO law = new LawDTO(1L, "Murphy", "If something can go wrong...", "murphy", "dev", true);
        GeneratedExcuseDTO excuse = new GeneratedExcuseDTO(
                "Test contexto", "Test causa", "Test consecuencia",
                "Test recomendacion", null, law, "dev", 12345L);

        when(generatorService.generateExcuseWithLaw(anyString())).thenReturn(excuse);

        // Act
        ResponseEntity<GeneratedExcuseDTO> response = controller.getRandomExcuseWithLaw("dev");

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getLaw());
        verify(generatorService).generateExcuseWithLaw(anyString());
    }

    @Test
    @DisplayName("Controller debe generar una excusa ULTRA")
    void testGetUltraExcuse() {
        // Arrange
        MemeDTO meme = new MemeDTO(1L, "Meme text", "tag1", "dev", true);
        LawDTO law = new LawDTO(1L, "Murphy", "If something can go wrong...", "murphy", "dev", true);
        GeneratedExcuseDTO excuse = new GeneratedExcuseDTO(
                "Test contexto", "Test causa", "Test consecuencia",
                "Test recomendacion", meme, law, "dev", 12345L);

        when(generatorService.generateUltraExcuse(anyString())).thenReturn(excuse);

        // Act
        ResponseEntity<GeneratedExcuseDTO> response = controller.getUltraExcuse("dev");

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getMeme());
        assertNotNull(response.getBody().getLaw());
        verify(generatorService).generateUltraExcuse(anyString());
    }

    @Test
    @DisplayName("Controller debe obtener la excusa del día")
    void testGetDailyExcuse() {
        // Arrange
        MemeDTO meme = new MemeDTO(1L, "Meme text", "tag1", "dev", true);
        LawDTO law = new LawDTO(1L, "Murphy", "If something can go wrong...", "murphy", "dev", true);
        GeneratedExcuseDTO dailyExcuse = new GeneratedExcuseDTO(
                "Test contexto", "Test causa", "Test consecuencia",
                "Test recomendacion", meme, law, "dev", 12345L);

        when(generatorService.getDailyExcuse(anyString())).thenReturn(dailyExcuse);

        // Act
        ResponseEntity<GeneratedExcuseDTO> response = controller.getDailyExcuse("dev");

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        verify(generatorService).getDailyExcuse(anyString());
    }

    @Test
    @DisplayName("Controller debe obtener la ley del día")
    void testGetDailyLaw() {
        // Arrange
        LawDTO law = new LawDTO(1L, "Murphy", "If something can go wrong...", "murphy", "dev", true);

        when(generatorService.getDailyLaw(anyString())).thenReturn(law);

        // Act
        ResponseEntity<LawDTO> response = controller.getDailyLaw("dev");

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals("Murphy", response.getBody().getSource());
        verify(generatorService).getDailyLaw(anyString());
    }

    @Test
    @DisplayName("Controller debe obtener el meme del día")
    void testGetDailyMeme() {
        // Arrange
        MemeDTO meme = new MemeDTO(1L, "Meme text", "tag1", "dev", true);

        when(generatorService.getDailyMeme(anyString())).thenReturn(meme);

        // Act
        ResponseEntity<MemeDTO> response = controller.getDailyMeme("dev");

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals("Meme text", response.getBody().getText());
        verify(generatorService).getDailyMeme(anyString());
    }

    @Test
    @DisplayName("Controller debe generar excusa con seed específico")
    void testGetExcuseWithSeed() {
        // Arrange
        GeneratedExcuseDTO excuse = new GeneratedExcuseDTO(
                "Test contexto", "Test causa", "Test consecuencia",
                "Test recomendacion", null, null, "dev", 54321L);

        when(generatorService.generateSimpleExcuse(anyString(), anyLong())).thenReturn(excuse);

        // Act
        ResponseEntity<GeneratedExcuseDTO> response = controller.getExcuseWithSeed(54321L, "dev");

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals(54321L, response.getBody().getSeed());
        verify(generatorService).generateSimpleExcuse(anyString(), anyLong());
    }

    @Test
    @DisplayName("Controller debe generar excusa específica para un rol")
    void testGetExcuseForRole() {
        // Arrange
        GeneratedExcuseDTO excuse = new GeneratedExcuseDTO(
                "Test contexto", "Test causa", "Test consecuencia",
                "Test recomendacion", null, null, "qa", 12345L);

        when(generatorService.getDailyExcuse(anyString())).thenReturn(excuse);

        // Act
        ResponseEntity<GeneratedExcuseDTO> response = controller.getDailyExcuse("qa");

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals("qa", response.getBody().getRole());
        verify(generatorService).getDailyExcuse(anyString());
    }

    @Test
    @DisplayName("Controller debe retornar 204 No Content cuando no hay ley disponible")
    void testGetDailyLawNoContent() {
        // Arrange
        when(generatorService.getDailyLaw(anyString())).thenReturn(null);

        // Act
        ResponseEntity<LawDTO> response = controller.getDailyLaw("dev");

        // Assert
        assertNotNull(response);
        assertEquals(204, response.getStatusCode().value());
        assertNull(response.getBody());
        verify(generatorService).getDailyLaw(anyString());
    }

    @Test
    @DisplayName("Controller debe retornar 204 No Content cuando no hay meme disponible")
    void testGetDailyMemeNoContent() {
        // Arrange
        when(generatorService.getDailyMeme(anyString())).thenReturn(null);

        // Act
        ResponseEntity<MemeDTO> response = controller.getDailyMeme("dev");

        // Assert
        assertNotNull(response);
        assertEquals(204, response.getStatusCode().value());
        assertNull(response.getBody());
        verify(generatorService).getDailyMeme(anyString());
    }

    @Test
    @DisplayName("Controller debe obtener múltiples excusas para un rol específico")
    void testGetExcusesForRole() {
        // Arrange
        GeneratedExcuseDTO excuse = new GeneratedExcuseDTO(
                "Test contexto", "Test causa", "Test consecuencia",
                "Test recomendacion", null, null, "dev", 12345L);

        when(generatorService.generateUltraExcuse(anyString())).thenReturn(excuse);

        // Act
        ResponseEntity<List<GeneratedExcuseDTO>> response = controller.getExcusesForRole("dev", 3);

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals(3, response.getBody().size());
        verify(generatorService, times(3)).generateUltraExcuse("dev");
    }

    @Test
    @DisplayName("Controller debe limitar el número de excusas a 5 como máximo")
    void testGetExcusesForRoleMaxLimit() {
        // Arrange
        GeneratedExcuseDTO excuse = new GeneratedExcuseDTO(
                "Test contexto", "Test causa", "Test consecuencia",
                "Test recomendacion", null, null, "qa", 12345L);

        when(generatorService.generateUltraExcuse(anyString())).thenReturn(excuse);

        // Act
        ResponseEntity<List<GeneratedExcuseDTO>> response = controller.getExcusesForRole("qa", 10);

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals(5, response.getBody().size()); // Debe estar limitado a 5
        verify(generatorService, times(5)).generateUltraExcuse("qa");
    }

    @Test
    @DisplayName("Controller debe generar una excusa cuando count es 1")
    void testGetExcusesForRoleSingleExcuse() {
        // Arrange
        GeneratedExcuseDTO excuse = new GeneratedExcuseDTO(
                "Test contexto", "Test causa", "Test consecuencia",
                "Test recomendacion", null, null, "devops", 12345L);

        when(generatorService.generateUltraExcuse(anyString())).thenReturn(excuse);

        // Act
        ResponseEntity<List<GeneratedExcuseDTO>> response = controller.getExcusesForRole("devops", 1);

        // Assert
        assertNotNull(response);
        assertTrue(response.getStatusCode().is2xxSuccessful());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        verify(generatorService, times(1)).generateUltraExcuse("devops");
    }
}
