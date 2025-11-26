package com.accenture.concept.excuses_api.application.service;

import com.accenture.concept.excuses_api.application.dto.ExcuseDTO;
import com.accenture.concept.excuses_api.domain.model.Excuse;
import com.accenture.concept.excuses_api.domain.service.ExcuseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ExcuseApplicationService - Tests")
class ExcuseApplicationServiceTest {

    @Mock
    private ExcuseService excuseService;

    private ExcuseApplicationService applicationService;

    @BeforeEach
    void setUp() {
        applicationService = new ExcuseApplicationService(excuseService);
    }

    @Test
    @DisplayName("Debe crear una excusa y retornar DTO")
    void testCreateExcuse() {
        // Arrange
        ExcuseDTO inputDTO = new ExcuseDTO(null, "Test excuse", "dev", true);
        Excuse savedExcuse = new Excuse();
        savedExcuse.setId(1L);
        savedExcuse.setText("Test excuse");
        savedExcuse.setCategory("dev");
        savedExcuse.setActive(true);

        when(excuseService.createExcuse(anyString(), anyString())).thenReturn(savedExcuse);

        // Act
        ExcuseDTO result = applicationService.createExcuse(inputDTO);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Test excuse", result.getText());
        assertEquals("dev", result.getCategory());
        assertTrue(result.isActive());
        verify(excuseService).createExcuse(anyString(), anyString());
    }

    @Test
    @DisplayName("Debe obtener excusa por ID y mapear a DTO")
    void testGetExcuseById() {
        // Arrange
        Long excuseId = 1L;
        Excuse excuse = new Excuse();
        excuse.setId(excuseId);
        excuse.setText("Test excuse");
        excuse.setCategory("dev");
        excuse.setActive(true);

        when(excuseService.getExcuseById(excuseId)).thenReturn(Optional.of(excuse));

        // Act
        Optional<ExcuseDTO> result = applicationService.getExcuseById(excuseId);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(excuseId, result.get().getId());
        assertEquals("Test excuse", result.get().getText());
        verify(excuseService).getExcuseById(excuseId);
    }

    @Test
    @DisplayName("Debe retornar Optional vacío cuando excusa no existe")
    void testGetExcuseByIdNotFound() {
        // Arrange
        Long excuseId = 999L;
        when(excuseService.getExcuseById(excuseId)).thenReturn(Optional.empty());

        // Act
        Optional<ExcuseDTO> result = applicationService.getExcuseById(excuseId);

        // Assert
        assertFalse(result.isPresent());
        verify(excuseService).getExcuseById(excuseId);
    }

    @Test
    @DisplayName("Debe obtener todas las excusas y mapearlas a DTOs")
    void testGetAllExcuses() {
        // Arrange
        Excuse excuse1 = new Excuse();
        excuse1.setId(1L);
        excuse1.setText("Excuse 1");
        excuse1.setCategory("dev");
        excuse1.setActive(true);

        Excuse excuse2 = new Excuse();
        excuse2.setId(2L);
        excuse2.setText("Excuse 2");
        excuse2.setCategory("qa");
        excuse2.setActive(true);

        when(excuseService.getAllExcuses()).thenReturn(List.of(excuse1, excuse2));

        // Act
        List<ExcuseDTO> result = applicationService.getAllExcuses();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Excuse 1", result.get(0).getText());
        assertEquals("Excuse 2", result.get(1).getText());
        verify(excuseService).getAllExcuses();
    }

    @Test
    @DisplayName("Debe retornar lista vacía de DTOs cuando no hay excusas")
    void testGetAllExcusesEmpty() {
        // Arrange
        when(excuseService.getAllExcuses()).thenReturn(List.of());

        // Act
        List<ExcuseDTO> result = applicationService.getAllExcuses();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(excuseService).getAllExcuses();
    }

    @Test
    @DisplayName("Debe eliminar una excusa")
    void testDeleteExcuse() {
        // Arrange
        Long excuseId = 1L;

        // Act
        applicationService.deleteExcuse(excuseId);

        // Assert
        verify(excuseService).deleteExcuse(excuseId);
    }

    @Test
    @DisplayName("Debe obtener excusas por categoría y mapearlas a DTOs")
    void testGetExcusesByCategory() {
        // Arrange
        String category = "dev";
        Excuse excuse1 = new Excuse();
        excuse1.setId(1L);
        excuse1.setText("Dev Excuse 1");
        excuse1.setCategory(category);
        excuse1.setActive(true);

        Excuse excuse2 = new Excuse();
        excuse2.setId(2L);
        excuse2.setText("Dev Excuse 2");
        excuse2.setCategory(category);
        excuse2.setActive(true);

        when(excuseService.getExcusesByCategory(category)).thenReturn(List.of(excuse1, excuse2));

        // Act
        List<ExcuseDTO> result = applicationService.getExcusesByCategory(category);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(e -> e.getCategory().equals(category)));
        verify(excuseService).getExcusesByCategory(category);
    }

    @Test
    @DisplayName("Debe retornar lista vacía de DTOs cuando no hay excusas en la categoría")
    void testGetExcusesByCategoryEmpty() {
        // Arrange
        String category = "unknown";
        when(excuseService.getExcusesByCategory(category)).thenReturn(List.of());

        // Act
        List<ExcuseDTO> result = applicationService.getExcusesByCategory(category);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(excuseService).getExcusesByCategory(category);
    }
}
