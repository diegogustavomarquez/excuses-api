package com.accenture.concept.excuses_api.adapter.out.persistence.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Entity Tests - JPA Entity Coverage")
class EntityTest {
    
    @Test
    @DisplayName("ExcuseEntity - constructors and setters")
    void testExcuseEntity() {
        ExcuseEntity entity = new ExcuseEntity();
        assertNotNull(entity);
        
        entity = new ExcuseEntity(1L, "Test", "Work", true);
        assertEquals(1L, entity.getId());
        assertEquals("Test", entity.getText());
        assertEquals("Work", entity.getCategory());
        assertTrue(entity.isActive());
        
        entity.setId(2L);
        entity.setText("Updated");
        entity.setCategory("Personal");
        entity.setActive(false);
        
        assertEquals(2L, entity.getId());
        assertEquals("Updated", entity.getText());
        assertEquals("Personal", entity.getCategory());
        assertFalse(entity.isActive());
    }
    
    @Test
    @DisplayName("ExcuseFragmentEntity - constructors and setters")
    void testExcuseFragmentEntity() {
        ExcuseFragmentEntity entity = new ExcuseFragmentEntity();
        assertNotNull(entity);
        
        entity = new ExcuseFragmentEntity(1L, "Context", "Cause", "Consequence", "Recommendation", "Role", true);
        assertEquals(1L, entity.getId());
        assertEquals("Context", entity.getContexto());
        
        entity.setId(5L);
        entity.setContexto("New Context");
        entity.setCausa("New Cause");
        
        assertEquals(5L, entity.getId());
        assertEquals("New Context", entity.getContexto());
    }
    
    @Test
    @DisplayName("LawEntity - constructors and setters")
    void testLawEntity() {
        LawEntity entity = new LawEntity();
        assertNotNull(entity);
        
        entity = new LawEntity(1L, "Source", "Law", "Tags", "Role", true);
        assertEquals(1L, entity.getId());
        assertEquals("Source", entity.getSource());
        assertEquals("Law", entity.getText());
        assertEquals("Tags", entity.getTags());
        assertEquals("Role", entity.getRole());
        assertTrue(entity.isActive());
        
        entity.setId(3L);
        entity.setSource("New Source");
        entity.setText("New Law");
        entity.setActive(false);
        
        assertEquals(3L, entity.getId());
        assertEquals("New Source", entity.getSource());
        assertEquals("New Law", entity.getText());
        assertFalse(entity.isActive());
    }
    
    @Test
    @DisplayName("MemeEntity - constructors and setters")
    void testMemeEntity() {
        MemeEntity entity = new MemeEntity();
        assertNotNull(entity);
        
        entity = new MemeEntity(1L, "Text", "Tags", "Role", true);
        assertEquals(1L, entity.getId());
        assertEquals("Text", entity.getText());
        assertEquals("Tags", entity.getTags());
        assertEquals("Role", entity.getRole());
        assertTrue(entity.isActive());
        
        entity.setId(4L);
        entity.setText("New Meme");
        entity.setTags("Funny");
        entity.setActive(true);
        
        assertEquals(4L, entity.getId());
        assertEquals("New Meme", entity.getText());
        assertEquals("Funny", entity.getTags());
        assertTrue(entity.isActive());
    }
    
    @Test
    @DisplayName("RoleEntity - constructors and setters")
    void testRoleEntity() {
        RoleEntity entity = new RoleEntity();
        assertNotNull(entity);
        
        entity = new RoleEntity(1L, "ADMIN", "Admin");
        assertEquals(1L, entity.getId());
        assertEquals("ADMIN", entity.getName());
        assertEquals("Admin", entity.getDescription());
        
        entity.setId(6L);
        entity.setName("USER");
        entity.setDescription("User Description");
        
        assertEquals(6L, entity.getId());
        assertEquals("USER", entity.getName());
        assertEquals("User Description", entity.getDescription());
    }
}
