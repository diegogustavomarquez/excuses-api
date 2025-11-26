package com.accenture.concept.excuses_api.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Domain Model Tests - Coverage for all models")
class DomainModelTest {
    
    // Excuse Model Tests
    @Test
    @DisplayName("Excuse - No-arg constructor creates empty object")
    void excuseNoArgConstructor() {
        Excuse excuse = new Excuse();
        assertNotNull(excuse);
    }
    
    @Test
    @DisplayName("Excuse - All-arg constructor initializes all fields")
    void excuseAllArgConstructor() {
        Excuse excuse = new Excuse(1L, "Test Excuse", "Work", true);
        assertEquals(1L, excuse.getId());
        assertEquals("Test Excuse", excuse.getText());
        assertEquals("Work", excuse.getCategory());
        assertTrue(excuse.isActive());
    }
    
    @Test
    @DisplayName("Excuse - setters work correctly")
    void excuseSetters() {
        Excuse excuse = new Excuse();
        excuse.setId(5L);
        excuse.setText("New Excuse");
        excuse.setCategory("Personal");
        excuse.setActive(false);
        
        assertEquals(5L, excuse.getId());
        assertEquals("New Excuse", excuse.getText());
        assertEquals("Personal", excuse.getCategory());
        assertFalse(excuse.isActive());
    }
    
    // ExcuseFragment Model Tests
    @Test
    @DisplayName("ExcuseFragment - No-arg constructor creates empty object")
    void excuseFragmentNoArgConstructor() {
        ExcuseFragment fragment = new ExcuseFragment();
        assertNotNull(fragment);
    }
    
    @Test
    @DisplayName("ExcuseFragment - All-arg constructor initializes all fields")
    void excuseFragmentAllArgConstructor() {
        ExcuseFragment fragment = new ExcuseFragment(1L, "Contexto", "Causa", "Consecuencia", "Recomendacion", "Role", true);
        assertEquals(1L, fragment.getId());
        assertEquals("Contexto", fragment.getContexto());
        assertEquals("Causa", fragment.getCausa());
        assertEquals("Consecuencia", fragment.getConsecuencia());
        assertEquals("Recomendacion", fragment.getRecomendacion());
        assertEquals("Role", fragment.getRole());
        assertTrue(fragment.isActive());
    }
    
    @Test
    @DisplayName("ExcuseFragment - setters work correctly")
    void excuseFragmentSetters() {
        ExcuseFragment fragment = new ExcuseFragment();
        fragment.setId(10L);
        fragment.setContexto("Updated Contexto");
        fragment.setCausa("Updated Causa");
        fragment.setConsecuencia("Updated Consecuencia");
        fragment.setRecomendacion("Updated Recomendacion");
        
        assertEquals(10L, fragment.getId());
        assertEquals("Updated Contexto", fragment.getContexto());
        assertEquals("Updated Causa", fragment.getCausa());
    }
    
    // Law Model Tests
    @Test
    @DisplayName("Law - No-arg constructor creates empty object")
    void lawNoArgConstructor() {
        Law law = new Law();
        assertNotNull(law);
    }
    
    @Test
    @DisplayName("Law - All-arg constructor initializes all fields")
    void lawAllArgConstructor() {
        Law law = new Law(1L, "Source", "Law Text", "Tags", "Role", true);
        assertEquals(1L, law.getId());
        assertEquals("Source", law.getSource());
        assertEquals("Law Text", law.getText());
        assertEquals("Tags", law.getTags());
        assertEquals("Role", law.getRole());
        assertTrue(law.isActive());
    }
    
    @Test
    @DisplayName("Law - setters work correctly")
    void lawSetters() {
        Law law = new Law();
        law.setId(7L);
        law.setSource("New Source");
        law.setText("Law Description");
        law.setActive(false);
        
        assertEquals(7L, law.getId());
        assertEquals("New Source", law.getSource());
        assertEquals("Law Description", law.getText());
        assertFalse(law.isActive());
    }
    
    // Meme Model Tests
    @Test
    @DisplayName("Meme - No-arg constructor creates empty object")
    void memeNoArgConstructor() {
        Meme meme = new Meme();
        assertNotNull(meme);
    }
    
    @Test
    @DisplayName("Meme - All-arg constructor initializes all fields")
    void memeAllArgConstructor() {
        Meme meme = new Meme(1L, "Meme Text", "Tags", "Role", true);
        assertEquals(1L, meme.getId());
        assertEquals("Meme Text", meme.getText());
        assertEquals("Tags", meme.getTags());
        assertEquals("Role", meme.getRole());
        assertTrue(meme.isActive());
    }
    
    @Test
    @DisplayName("Meme - setters work correctly")
    void memeSetters() {
        Meme meme = new Meme();
        meme.setId(6L);
        meme.setText("New Meme");
        meme.setTags("Funny");
        meme.setActive(true);
        
        assertEquals(6L, meme.getId());
        assertEquals("New Meme", meme.getText());
        assertEquals("Funny", meme.getTags());
        assertTrue(meme.isActive());
    }
    
    // Role Model Tests
    @Test
    @DisplayName("Role - No-arg constructor creates empty object")
    void roleNoArgConstructor() {
        Role role = new Role();
        assertNotNull(role);
    }
    
    @Test
    @DisplayName("Role - All-arg constructor initializes all fields")
    void roleAllArgConstructor() {
        Role role = new Role(1L, "ADMIN", "Administrator");
        assertEquals(1L, role.getId());
        assertEquals("ADMIN", role.getName());
        assertEquals("Administrator", role.getDescription());
    }
    
    @Test
    @DisplayName("Role - setters work correctly")
    void roleSetters() {
        Role role = new Role();
        role.setId(3L);
        role.setName("USER");
        role.setDescription("Regular User");
        
        assertEquals(3L, role.getId());
        assertEquals("USER", role.getName());
        assertEquals("Regular User", role.getDescription());
    }
}
