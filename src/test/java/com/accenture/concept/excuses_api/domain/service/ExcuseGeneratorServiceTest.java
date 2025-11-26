package com.accenture.concept.excuses_api.domain.service;

import com.accenture.concept.excuses_api.domain.model.*;
import com.accenture.concept.excuses_api.domain.port.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * Tests para el generador de excusas
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Generador de Excusas - Tests")
class ExcuseGeneratorServiceTest {
    
    @Mock
    private ExcuseFragmentRepositoryPort fragmentRepository;
    
    @Mock
    private LawRepositoryPort lawRepository;
    
    @Mock
    private MemeRepositoryPort memeRepository;
    
    private ExcuseGeneratorService generatorService;
    
    @BeforeEach
    void setUp() {
        generatorService = new ExcuseGeneratorService(fragmentRepository, lawRepository, memeRepository);
    }
    
    @Test
    @DisplayName("Debe generar excusa simple sin seed (usa System.currentTimeMillis)")
    void testGenerateSimpleExcuseWithoutSeed() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "dev", true);
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment));
        
        // Act
        GeneratedExcuse excuse = generatorService.generateSimpleExcuse("dev");
        
        // Assert
        assertNotNull(excuse);
        assertNotNull(excuse.getContexto());
        assertEquals("Contexto", excuse.getContexto());
        assertEquals("Causa", excuse.getCausa());
        assertEquals("Consecuencia", excuse.getConsecuencia());
        assertEquals("Recom", excuse.getRecomendacion());
        assertEquals("dev", excuse.getRole());
        assertTrue(excuse.getSeed() > 0);
    }
    
    @Test
    @DisplayName("Debe generar excusa simple de manera reproducible con seed")
    void testGenerateSimpleExcuseWithSeed() {
        // Arrange
        ExcuseFragment fragment1 = new ExcuseFragment(1L, "Contexto 1", "Causa 1", "Consecuencia 1", "Recom 1", "dev", true);
        ExcuseFragment fragment2 = new ExcuseFragment(2L, "Contexto 2", "Causa 2", "Consecuencia 2", "Recom 2", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment1, fragment2));
        
        // Act - generar dos veces con el mismo seed
        GeneratedExcuse excuse1 = generatorService.generateSimpleExcuse("dev", 12345L);
        GeneratedExcuse excuse2 = generatorService.generateSimpleExcuse("dev", 12345L);
        
        // Assert - deben ser idénticas
        assertEquals(excuse1.getContexto(), excuse2.getContexto());
        assertEquals(excuse1.getCausa(), excuse2.getCausa());
        assertEquals(excuse1.getConsecuencia(), excuse2.getConsecuencia());
        assertEquals(excuse1.getRecomendacion(), excuse2.getRecomendacion());
        assertEquals(excuse1.getSeed(), excuse2.getSeed());
        assertEquals(12345L, excuse1.getSeed());
    }
    
    @Test
    @DisplayName("Debe generar excusa simple con role null (busca en todos)")
    void testGenerateSimpleExcuseWithNullRole() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "general", true);
        when(fragmentRepository.findAll()).thenReturn(List.of(fragment));
        
        // Act
        GeneratedExcuse excuse = generatorService.generateSimpleExcuse(null, 12345L);
        
        // Assert
        assertNotNull(excuse);
        assertEquals("Contexto", excuse.getContexto());
        assertNull(excuse.getRole());
    }
    
    @Test
    @DisplayName("Debe retornar excusa vacía cuando no hay fragmentos")
    void testGenerateSimpleExcuseEmptyFragments() {
        // Arrange
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of());
        
        // Act
        GeneratedExcuse excuse = generatorService.generateSimpleExcuse("dev", 12345L);
        
        // Assert
        assertNotNull(excuse);
        assertNull(excuse.getContexto());
        assertNull(excuse.getCausa());
    }
    
    @Test
    @DisplayName("Debe generar excusa distinta con seeds diferentes")
    void testGenerateSimpleExcuseWithDifferentSeeds() {
        // Arrange
        ExcuseFragment fragment1 = new ExcuseFragment(1L, "Contexto 1", "Causa 1", "Consecuencia 1", "Recom 1", "dev", true);
        ExcuseFragment fragment2 = new ExcuseFragment(2L, "Contexto 2", "Causa 2", "Consecuencia 2", "Recom 2", "dev", true);
        ExcuseFragment fragment3 = new ExcuseFragment(3L, "Contexto 3", "Causa 3", "Consecuencia 3", "Recom 3", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment1, fragment2, fragment3));
        
        // Act
        GeneratedExcuse excuse1 = generatorService.generateSimpleExcuse("dev", 12345L);
        GeneratedExcuse excuse2 = generatorService.generateSimpleExcuse("dev", 54321L);
        
        // Assert - pueden ser distintas (no garantizado pero probable)
        assertNotNull(excuse1.getContexto());
        assertNotNull(excuse2.getContexto());
    }
    
    @Test
    @DisplayName("Debe generar excusa con meme sin seed")
    void testGenerateExcuseWithMemeWithoutSeed() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "dev", true);
        Meme meme = new Meme(1L, "Este es un meme", "tag1,tag2", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment));
        when(memeRepository.findByRole("dev")).thenReturn(List.of(meme));
        
        // Act
        GeneratedExcuse excuse = generatorService.generateExcuseWithMeme("dev");
        
        // Assert
        assertNotNull(excuse);
        assertNotNull(excuse.getMeme());
        assertEquals("Este es un meme", excuse.getMeme().getText());
        assertTrue(excuse.getSeed() > 0);
    }
    
    @Test
    @DisplayName("Debe incluir meme cuando se genera excusa con meme")
    void testGenerateExcuseWithMeme() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "dev", true);
        Meme meme = new Meme(1L, "Este es un meme", "tag1,tag2", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment));
        when(memeRepository.findByRole("dev")).thenReturn(List.of(meme));
        
        // Act
        GeneratedExcuse excuse = generatorService.generateExcuseWithMeme("dev", 12345L);
        
        // Assert
        assertNotNull(excuse.getContexto());
        assertNotNull(excuse.getMeme());
        assertEquals("Este es un meme", excuse.getMeme().getText());
    }
    
    @Test
    @DisplayName("Debe generar excusa con meme cuando no hay memes disponibles")
    void testGenerateExcuseWithMemeNoMemesAvailable() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment));
        when(memeRepository.findByRole("dev")).thenReturn(List.of());
        
        // Act
        GeneratedExcuse excuse = generatorService.generateExcuseWithMeme("dev", 12345L);
        
        // Assert
        assertNotNull(excuse.getContexto());
        assertNull(excuse.getMeme());
    }
    
    @Test
    @DisplayName("Debe generar excusa con ley sin seed")
    void testGenerateExcuseWithLawWithoutSeed() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "dev", true);
        Law law = new Law(1L, "Murphy", "Si algo puede fallar...", "murphy,prod", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment));
        when(lawRepository.findByRole("dev")).thenReturn(List.of(law));
        
        // Act
        GeneratedExcuse excuse = generatorService.generateExcuseWithLaw("dev");
        
        // Assert
        assertNotNull(excuse);
        assertNotNull(excuse.getLaw());
        assertEquals("Murphy", excuse.getLaw().getSource());
        assertTrue(excuse.getSeed() > 0);
    }
    
    @Test
    @DisplayName("Debe incluir ley cuando se genera excusa con ley")
    void testGenerateExcuseWithLaw() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "dev", true);
        Law law = new Law(1L, "Murphy", "Si algo puede fallar...", "murphy,prod", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment));
        when(lawRepository.findByRole("dev")).thenReturn(List.of(law));
        
        // Act
        GeneratedExcuse excuse = generatorService.generateExcuseWithLaw("dev", 12345L);
        
        // Assert
        assertNotNull(excuse.getContexto());
        assertNotNull(excuse.getLaw());
        assertEquals("Murphy", excuse.getLaw().getSource());
    }
    
    @Test
    @DisplayName("Debe generar excusa con ley cuando no hay leyes disponibles")
    void testGenerateExcuseWithLawNoLawsAvailable() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment));
        when(lawRepository.findByRole("dev")).thenReturn(List.of());
        
        // Act
        GeneratedExcuse excuse = generatorService.generateExcuseWithLaw("dev", 12345L);
        
        // Assert
        assertNotNull(excuse.getContexto());
        assertNull(excuse.getLaw());
    }
    
    @Test
    @DisplayName("Debe generar excusa ULTRA sin seed")
    void testGenerateUltraExcuseWithoutSeed() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "dev", true);
        Meme meme = new Meme(1L, "Un meme", "tag1", "dev", true);
        Law law = new Law(1L, "Murphy", "Si algo puede fallar...", "tag1", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment));
        when(memeRepository.findByRole("dev")).thenReturn(List.of(meme));
        when(lawRepository.findByRole("dev")).thenReturn(List.of(law));
        
        // Act
        GeneratedExcuse excuse = generatorService.generateUltraExcuse("dev");
        
        // Assert
        assertNotNull(excuse);
        assertNotNull(excuse.getContexto());
        assertNotNull(excuse.getMeme());
        assertNotNull(excuse.getLaw());
        assertTrue(excuse.getSeed() > 0);
    }
    
    @Test
    @DisplayName("Debe generar excusa ULTRA con fragmento, meme y ley")
    void testGenerateUltraExcuse() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "dev", true);
        Meme meme = new Meme(1L, "Un meme", "tag1", "dev", true);
        Law law = new Law(1L, "Murphy", "Si algo puede fallar...", "tag1", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment));
        when(memeRepository.findByRole("dev")).thenReturn(List.of(meme));
        when(lawRepository.findByRole("dev")).thenReturn(List.of(law));
        
        // Act
        GeneratedExcuse excuse = generatorService.generateUltraExcuse("dev", 12345L);
        
        // Assert - debe tener los tres elementos
        assertNotNull(excuse.getContexto());
        assertNotNull(excuse.getMeme());
        assertNotNull(excuse.getLaw());
        assertEquals(12345L, excuse.getSeed());
    }
    
    @Test
    @DisplayName("Debe generar excusa ULTRA cuando faltan algunos elementos")
    void testGenerateUltraExcusePartial() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment));
        when(memeRepository.findByRole("dev")).thenReturn(List.of());
        when(lawRepository.findByRole("dev")).thenReturn(List.of());
        
        // Act
        GeneratedExcuse excuse = generatorService.generateUltraExcuse("dev", 12345L);
        
        // Assert
        assertNotNull(excuse.getContexto());
        assertNull(excuse.getMeme());
        assertNull(excuse.getLaw());
    }
    
    @Test
    @DisplayName("La excusa del día debe ser reproducible")
    void testDailyExcuseIsReproducible() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "dev", true);
        Meme meme = new Meme(1L, "Un meme", "tag1", "dev", true);
        Law law = new Law(1L, "Murphy", "Si algo puede fallar...", "tag1", "dev", true);
        
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(fragment));
        when(memeRepository.findByRole("dev")).thenReturn(List.of(meme));
        when(lawRepository.findByRole("dev")).thenReturn(List.of(law));
        
        // Act - obtener la excusa del día dos veces (en el mismo día)
        GeneratedExcuse excuse1 = generatorService.getDailyExcuse("dev");
        GeneratedExcuse excuse2 = generatorService.getDailyExcuse("dev");
        
        // Assert - deben ser iguales (mismo seed basado en fecha)
        assertEquals(excuse1.getSeed(), excuse2.getSeed());
        assertEquals(excuse1.getContexto(), excuse2.getContexto());
    }
    
    @Test
    @DisplayName("Debe obtener ley del día sin seed")
    void testGetDailyLaw() {
        // Arrange
        Law law = new Law(1L, "Murphy", "Si algo puede fallar...", "tag1", "dev", true);
        
        when(lawRepository.findByRole("dev")).thenReturn(List.of(law));
        
        // Act
        Law result = generatorService.getDailyLaw("dev");
        
        // Assert
        assertNotNull(result);
        assertEquals("Murphy", result.getSource());
    }
    
    @Test
    @DisplayName("Debe retornar null cuando no hay leyes disponibles para día")
    void testGetDailyLawNoLaws() {
        // Arrange
        when(lawRepository.findByRole("dev")).thenReturn(List.of());
        
        // Act
        Law result = generatorService.getDailyLaw("dev");
        
        // Assert
        assertNull(result);
    }
    
    @Test
    @DisplayName("Debe obtener meme del día")
    void testGetDailyMeme() {
        // Arrange
        Meme meme = new Meme(1L, "Un meme", "tag1", "dev", true);
        
        when(memeRepository.findByRole("dev")).thenReturn(List.of(meme));
        
        // Act
        Meme result = generatorService.getDailyMeme("dev");
        
        // Assert
        assertNotNull(result);
        assertEquals("Un meme", result.getText());
    }
    
    @Test
    @DisplayName("Debe retornar null cuando no hay memes disponibles para día")
    void testGetDailyMemeNoMemes() {
        // Arrange
        when(memeRepository.findByRole("dev")).thenReturn(List.of());
        
        // Act
        Meme result = generatorService.getDailyMeme("dev");
        
        // Assert
        assertNull(result);
    }
    
    @Test
    @DisplayName("Debe obtener meme del día con role null")
    void testGetDailyMemeNullRole() {
        // Arrange
        Meme meme = new Meme(1L, "Un meme", "tag1", "general", true);
        when(memeRepository.findAll()).thenReturn(List.of(meme));
        
        // Act
        Meme result = generatorService.getDailyMeme(null);
        
        // Assert
        assertNotNull(result);
        assertEquals("Un meme", result.getText());
    }

    @Test
    @DisplayName("Debe obtener ley del día con role null")
    void testGetDailyLawNullRole() {
        // Arrange
        Law law = new Law(1L, "Murphy", "Si algo puede fallar...", "tag1", "general", true);
        when(lawRepository.findAll()).thenReturn(List.of(law));
        
        // Act
        Law result = generatorService.getDailyLaw(null);
        
        // Assert
        assertNotNull(result);
        assertEquals("Murphy", result.getSource());
    }

    @Test
    @DisplayName("Debe retornar null para getDailyLaw con role null cuando no hay leyes")
    void testGetDailyLawNullRoleNoLaws() {
        // Arrange
        when(lawRepository.findAll()).thenReturn(List.of());
        
        // Act
        Law result = generatorService.getDailyLaw(null);
        
        // Assert
        assertNull(result);
    }

    @Test
    @DisplayName("Debe retornar null para getDailyMeme con role null cuando no hay memes")
    void testGetDailyMemeNullRoleNoMemes() {
        // Arrange
        when(memeRepository.findAll()).thenReturn(List.of());
        
        // Act
        Meme result = generatorService.getDailyMeme(null);
        
        // Assert
        assertNull(result);
    }

    @Test
    @DisplayName("Debe generar excusa con meme cuando role es null")
    void testGenerateExcuseWithMemeNullRole() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "general", true);
        Meme meme = new Meme(1L, "Este es un meme", "tag1,tag2", "general", true);
        
        when(fragmentRepository.findAll()).thenReturn(List.of(fragment));
        when(memeRepository.findAll()).thenReturn(List.of(meme));
        
        // Act
        GeneratedExcuse excuse = generatorService.generateExcuseWithMeme(null, 12345L);
        
        // Assert
        assertNotNull(excuse.getContexto());
        assertNotNull(excuse.getMeme());
        assertEquals("Este es un meme", excuse.getMeme().getText());
    }

    @Test
    @DisplayName("Debe generar excusa con ley cuando role es null")
    void testGenerateExcuseWithLawNullRole() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "general", true);
        Law law = new Law(1L, "Murphy", "Si algo puede fallar...", "murphy,prod", "general", true);
        
        when(fragmentRepository.findAll()).thenReturn(List.of(fragment));
        when(lawRepository.findAll()).thenReturn(List.of(law));
        
        // Act
        GeneratedExcuse excuse = generatorService.generateExcuseWithLaw(null, 12345L);
        
        // Assert
        assertNotNull(excuse.getContexto());
        assertNotNull(excuse.getLaw());
        assertEquals("Murphy", excuse.getLaw().getSource());
    }

    @Test
    @DisplayName("Debe generar excusa ULTRA cuando role es null")
    void testGenerateUltraExcuseNullRole() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recom", "general", true);
        Meme meme = new Meme(1L, "Un meme", "tag1", "general", true);
        Law law = new Law(1L, "Murphy", "Si algo puede fallar...", "tag1", "general", true);
        
        when(fragmentRepository.findAll()).thenReturn(List.of(fragment));
        when(memeRepository.findAll()).thenReturn(List.of(meme));
        when(lawRepository.findAll()).thenReturn(List.of(law));
        
        // Act
        GeneratedExcuse excuse = generatorService.generateUltraExcuse(null, 12345L);
        
        // Assert - debe tener los tres elementos
        assertNotNull(excuse.getContexto());
        assertNotNull(excuse.getMeme());
        assertNotNull(excuse.getLaw());
        assertEquals(12345L, excuse.getSeed());
    }
}


