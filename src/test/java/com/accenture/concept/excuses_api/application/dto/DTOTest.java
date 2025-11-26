package com.accenture.concept.excuses_api.application.dto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("DTO Tests - Coverage for all DTOs")
class DTOTest {
    
    // ExcuseDTO Tests
    @Test
    @DisplayName("ExcuseDTO - No-arg constructor creates empty object")
    void excuseDTONoArgConstructor() {
        ExcuseDTO dto = new ExcuseDTO();
        assertNotNull(dto);
    }
    
    @Test
    @DisplayName("ExcuseDTO - All-arg constructor initializes all fields")
    void excuseDTOAllArgConstructor() {
        ExcuseDTO dto = new ExcuseDTO(1L, "Test Excuse", "Work", true);
        assertEquals(1L, dto.getId());
        assertEquals("Test Excuse", dto.getText());
        assertEquals("Work", dto.getCategory());
        assertTrue(dto.isActive());
    }
    
    @Test
    @DisplayName("ExcuseDTO - setters work correctly")
    void excuseDTOSetters() {
        ExcuseDTO dto = new ExcuseDTO();
        dto.setId(5L);
        dto.setText("New Text");
        dto.setCategory("Personal");
        dto.setActive(false);
        
        assertEquals(5L, dto.getId());
        assertEquals("New Text", dto.getText());
        assertEquals("Personal", dto.getCategory());
        assertFalse(dto.isActive());
    }
    
    // ExcuseFragmentDTO Tests
    @Test
    @DisplayName("ExcuseFragmentDTO - No-arg constructor creates empty object")
    void excuseFragmentDTONoArgConstructor() {
        ExcuseFragmentDTO dto = new ExcuseFragmentDTO();
        assertNotNull(dto);
    }
    
    @Test
    @DisplayName("ExcuseFragmentDTO - All-arg constructor initializes all fields")
    void excuseFragmentDTOAllArgConstructor() {
        ExcuseFragmentDTO dto = new ExcuseFragmentDTO(1L, "Contexto", "Causa", "Consecuencia", "Recomendacion", "Role", true);
        assertEquals(1L, dto.getId());
        assertEquals("Contexto", dto.getContexto());
        assertEquals("Causa", dto.getCausa());
        assertEquals("Consecuencia", dto.getConsecuencia());
        assertEquals("Recomendacion", dto.getRecomendacion());
        assertEquals("Role", dto.getRole());
        assertTrue(dto.isActive());
    }
    
    @Test
    @DisplayName("ExcuseFragmentDTO - setters work correctly")
    void excuseFragmentDTOSetters() {
        ExcuseFragmentDTO dto = new ExcuseFragmentDTO();
        dto.setId(10L);
        dto.setContexto("Updated Contexto");
        dto.setCausa("Updated Causa");
        
        assertEquals(10L, dto.getId());
        assertEquals("Updated Contexto", dto.getContexto());
        assertEquals("Updated Causa", dto.getCausa());
    }
    
    // GeneratedExcuseDTO Tests
    @Test
    @DisplayName("GeneratedExcuseDTO - No-arg constructor creates empty object")
    void generatedExcuseDTONoArgConstructor() {
        GeneratedExcuseDTO dto = new GeneratedExcuseDTO();
        assertNotNull(dto);
    }
    
    @Test
    @DisplayName("GeneratedExcuseDTO - All-arg constructor initializes all fields")
    void generatedExcuseDTOAllArgConstructor() {
        GeneratedExcuseDTO dto = new GeneratedExcuseDTO("Contexto", "Causa", "Consecuencia", "Recomendacion", null, null, "Role", 100L);
        assertEquals("Contexto", dto.getContexto());
        assertEquals("Causa", dto.getCausa());
        assertEquals("Consecuencia", dto.getConsecuencia());
        assertEquals(100L, dto.getSeed());
    }
    
    @Test
    @DisplayName("GeneratedExcuseDTO - setters work correctly")
    void generatedExcuseDTOSetter() {
        GeneratedExcuseDTO dto = new GeneratedExcuseDTO();
        dto.setContexto("New Contexto");
        dto.setSeed(200L);
        
        assertEquals("New Contexto", dto.getContexto());
        assertEquals(200L, dto.getSeed());
    }
    
    // LawDTO Tests
    @Test
    @DisplayName("LawDTO - No-arg constructor creates empty object")
    void lawDTONoArgConstructor() {
        LawDTO dto = new LawDTO();
        assertNotNull(dto);
    }
    
    @Test
    @DisplayName("LawDTO - All-arg constructor initializes all fields")
    void lawDTOAllArgConstructor() {
        LawDTO dto = new LawDTO(1L, "Source", "Law Text", "Tags", "Role", true);
        assertEquals(1L, dto.getId());
        assertEquals("Source", dto.getSource());
        assertEquals("Law Text", dto.getText());
        assertEquals("Tags", dto.getTags());
        assertEquals("Role", dto.getRole());
        assertTrue(dto.isActive());
    }
    
    @Test
    @DisplayName("LawDTO - setters work correctly")
    void lawDTOSetters() {
        LawDTO dto = new LawDTO();
        dto.setId(7L);
        dto.setSource("New Source");
        dto.setText("Law Description");
        dto.setActive(false);
        
        assertEquals(7L, dto.getId());
        assertEquals("New Source", dto.getSource());
        assertEquals("Law Description", dto.getText());
        assertFalse(dto.isActive());
    }
    
    // RoleDTO Tests
    @Test
    @DisplayName("RoleDTO - No-arg constructor creates empty object")
    void roleDTONoArgConstructor() {
        RoleDTO dto = new RoleDTO();
        assertNotNull(dto);
    }
    
    @Test
    @DisplayName("RoleDTO - All-arg constructor initializes all fields")
    void roleDTOAllArgConstructor() {
        RoleDTO dto = new RoleDTO(1L, "ADMIN", "Administrator");
        assertEquals(1L, dto.getId());
        assertEquals("ADMIN", dto.getName());
        assertEquals("Administrator", dto.getDescription());
    }
    
    @Test
    @DisplayName("RoleDTO - setters work correctly")
    void roleDTOSetters() {
        RoleDTO dto = new RoleDTO();
        dto.setId(3L);
        dto.setName("USER");
        dto.setDescription("Regular User");
        
        assertEquals(3L, dto.getId());
        assertEquals("USER", dto.getName());
        assertEquals("Regular User", dto.getDescription());
    }
    
    // MemeDTO Tests
    @Test
    @DisplayName("MemeDTO - No-arg constructor creates empty object")
    void memeDTONoArgConstructor() {
        MemeDTO dto = new MemeDTO();
        assertNotNull(dto);
    }
    
    @Test
    @DisplayName("MemeDTO - All-arg constructor initializes all fields")
    void memeDTOAllArgConstructor() {
        MemeDTO dto = new MemeDTO(1L, "Meme Text", "Funny", "Role", true);
        assertEquals(1L, dto.getId());
        assertEquals("Meme Text", dto.getText());
        assertEquals("Funny", dto.getTags());
        assertEquals("Role", dto.getRole());
        assertTrue(dto.isActive());
    }
    
    @Test
    @DisplayName("MemeDTO - setters work correctly")
    void memeDTOSetters() {
        MemeDTO dto = new MemeDTO();
        dto.setId(6L);
        dto.setText("New Meme");
        dto.setTags("Comedy");
        dto.setActive(true);
        
        assertEquals(6L, dto.getId());
        assertEquals("New Meme", dto.getText());
        assertEquals("Comedy", dto.getTags());
        assertTrue(dto.isActive());
    }
}
