package com.accenture.concept.excuses_api.domain.service;

import com.accenture.concept.excuses_api.domain.model.Excuse;
import com.accenture.concept.excuses_api.domain.port.ExcuseRepositoryPort;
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
@DisplayName("ExcuseService - Tests")
class ExcuseServiceTest {

    @Mock
    private ExcuseRepositoryPort excuseRepositoryPort;

    private ExcuseService excuseService;

    @BeforeEach
    void setUp() {
        excuseService = new ExcuseService(excuseRepositoryPort);
    }

    @Test
    @DisplayName("Debe crear una excusa correctamente")
    void testCreateExcuse() {
        // Arrange
        String text = "Test excuse";
        String category = "dev";
        Excuse savedExcuse = new Excuse();
        savedExcuse.setId(1L);
        savedExcuse.setText(text);
        savedExcuse.setCategory(category);
        savedExcuse.setActive(true);

        when(excuseRepositoryPort.save(any(Excuse.class))).thenReturn(savedExcuse);

        // Act
        Excuse result = excuseService.createExcuse(text, category);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(text, result.getText());
        assertEquals(category, result.getCategory());
        assertTrue(result.isActive());
        verify(excuseRepositoryPort).save(any(Excuse.class));
    }

    @Test
    @DisplayName("Debe obtener una excusa por ID")
    void testGetExcuseById() {
        // Arrange
        Long excuseId = 1L;
        Excuse excuse = new Excuse();
        excuse.setId(excuseId);
        excuse.setText("Test excuse");
        excuse.setCategory("dev");
        excuse.setActive(true);

        when(excuseRepositoryPort.findById(excuseId)).thenReturn(Optional.of(excuse));

        // Act
        Optional<Excuse> result = excuseService.getExcuseById(excuseId);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(excuseId, result.get().getId());
        assertEquals("Test excuse", result.get().getText());
        verify(excuseRepositoryPort).findById(excuseId);
    }

    @Test
    @DisplayName("Debe retornar Optional vacío cuando no existe excusa por ID")
    void testGetExcuseByIdNotFound() {
        // Arrange
        Long excuseId = 999L;
        when(excuseRepositoryPort.findById(excuseId)).thenReturn(Optional.empty());

        // Act
        Optional<Excuse> result = excuseService.getExcuseById(excuseId);

        // Assert
        assertFalse(result.isPresent());
        verify(excuseRepositoryPort).findById(excuseId);
    }

    @Test
    @DisplayName("Debe obtener todas las excusas")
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

        when(excuseRepositoryPort.findAll()).thenReturn(List.of(excuse1, excuse2));

        // Act
        List<Excuse> result = excuseService.getAllExcuses();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Excuse 1", result.get(0).getText());
        assertEquals("Excuse 2", result.get(1).getText());
        verify(excuseRepositoryPort).findAll();
    }

    @Test
    @DisplayName("Debe retornar lista vacía cuando no hay excusas")
    void testGetAllExcusesEmpty() {
        // Arrange
        when(excuseRepositoryPort.findAll()).thenReturn(List.of());

        // Act
        List<Excuse> result = excuseService.getAllExcuses();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(excuseRepositoryPort).findAll();
    }

    @Test
    @DisplayName("Debe eliminar una excusa correctamente")
    void testDeleteExcuse() {
        // Arrange
        Long excuseId = 1L;

        // Act
        excuseService.deleteExcuse(excuseId);

        // Assert
        verify(excuseRepositoryPort).delete(excuseId);
    }

    @Test
    @DisplayName("Debe obtener excusas por categoría")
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

        when(excuseRepositoryPort.findByCategory(category)).thenReturn(List.of(excuse1, excuse2));

        // Act
        List<Excuse> result = excuseService.getExcusesByCategory(category);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(e -> e.getCategory().equals(category)));
        verify(excuseRepositoryPort).findByCategory(category);
    }

    @Test
    @DisplayName("Debe retornar lista vacía cuando no hay excusas en la categoría")
    void testGetExcusesByCategoryEmpty() {
        // Arrange
        String category = "unknown";
        when(excuseRepositoryPort.findByCategory(category)).thenReturn(List.of());

        // Act
        List<Excuse> result = excuseService.getExcusesByCategory(category);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(excuseRepositoryPort).findByCategory(category);
    }
}
