package com.accenture.concept.excuses_api.adapter.out.persistence.adapter;

import com.accenture.concept.excuses_api.adapter.out.persistence.entity.*;
import com.accenture.concept.excuses_api.adapter.out.persistence.repository.*;
import com.accenture.concept.excuses_api.domain.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Persistence Adapters - Tests")
class PersistenceAdapterTest {

    @Mock
    private ExcuseJpaRepository excuseRepository;

    @Mock
    private ExcuseFragmentJpaRepository fragmentRepository;

    @Mock
    private LawJpaRepository lawRepository;

    @Mock
    private MemeJpaRepository memeRepository;

    @Mock
    private RoleJpaRepository roleRepository;

    private ExcusePersistenceAdapter excuseAdapter;
    private ExcuseFragmentPersistenceAdapter fragmentAdapter;
    private LawPersistenceAdapter lawAdapter;
    private MemePersistenceAdapter memeAdapter;
    private RolePersistenceAdapter roleAdapter;

    @BeforeEach
    void setUp() {
        excuseAdapter = new ExcusePersistenceAdapter(excuseRepository);
        fragmentAdapter = new ExcuseFragmentPersistenceAdapter(fragmentRepository);
        lawAdapter = new LawPersistenceAdapter(lawRepository);
        memeAdapter = new MemePersistenceAdapter(memeRepository);
        roleAdapter = new RolePersistenceAdapter(roleRepository);
    }

    @Test
    @DisplayName("ExcusePersistenceAdapter debe guardar una excusa")
    void testSaveExcuse() {
        // Arrange
        Excuse excuse = new Excuse(null, "Test excuse", "dev", true);
        ExcuseEntity entity = new ExcuseEntity(null, "Test excuse", "dev", true);
        entity.setId(1L);

        when(excuseRepository.save(any())).thenReturn(entity);

        // Act
        Excuse result = excuseAdapter.save(excuse);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Test excuse", result.getText());
        verify(excuseRepository).save(any());
    }

    @Test
    @DisplayName("ExcusePersistenceAdapter debe obtener una excusa por id")
    void testFindExcuseById() {
        // Arrange
        ExcuseEntity entity = new ExcuseEntity(1L, "Test excuse", "dev", true);
        when(excuseRepository.findById(1L)).thenReturn(Optional.of(entity));

        // Act
        Optional<Excuse> result = excuseAdapter.findById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals("Test excuse", result.get().getText());
        verify(excuseRepository).findById(1L);
    }

    @Test
    @DisplayName("ExcusePersistenceAdapter debe listar todas las excusas")
    void testFindAllExcuses() {
        // Arrange
        ExcuseEntity entity1 = new ExcuseEntity(1L, "Excuse 1", "dev", true);
        ExcuseEntity entity2 = new ExcuseEntity(2L, "Excuse 2", "qa", true);

        when(excuseRepository.findAll()).thenReturn(List.of(entity1, entity2));

        // Act
        List<Excuse> result = excuseAdapter.findAll();

        // Assert
        assertEquals(2, result.size());
        assertEquals("Excuse 1", result.get(0).getText());
        verify(excuseRepository).findAll();
    }

    @Test
    @DisplayName("ExcuseFragmentPersistenceAdapter debe guardar un fragmento")
    void testSaveFragment() {
        // Arrange
        ExcuseFragment fragment = new ExcuseFragment(null, "Context", "Cause", "Consequence", "Recommendation", "dev", true);
        ExcuseFragmentEntity entity = new ExcuseFragmentEntity(null, "Context", "Cause", "Consequence", "Recommendation", "dev", true);
        entity.setId(1L);

        when(fragmentRepository.save(any())).thenReturn(entity);

        // Act
        ExcuseFragment result = fragmentAdapter.save(fragment);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Context", result.getContexto());
        verify(fragmentRepository).save(any());
    }

    @Test
    @DisplayName("ExcuseFragmentPersistenceAdapter debe listar fragmentos por rol")
    void testFindFragmentsByRole() {
        // Arrange
        ExcuseFragmentEntity entity = new ExcuseFragmentEntity(1L, "Context", "Cause", "Consequence", "Recommendation", "dev", true);
        when(fragmentRepository.findByRole("dev")).thenReturn(List.of(entity));

        // Act
        List<ExcuseFragment> result = fragmentAdapter.findByRole("dev");

        // Assert
        assertEquals(1, result.size());
        assertEquals("Context", result.get(0).getContexto());
        verify(fragmentRepository).findByRole("dev");
    }

    @Test
    @DisplayName("LawPersistenceAdapter debe guardar una ley")
    void testSaveLaw() {
        // Arrange
        Law law = new Law(null, "Murphy", "If something can go wrong...", "murphy,prod", "dev", true);
        LawEntity entity = new LawEntity(null, "Murphy", "If something can go wrong...", "murphy,prod", "dev", true);
        entity.setId(1L);

        when(lawRepository.save(any())).thenReturn(entity);

        // Act
        Law result = lawAdapter.save(law);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Murphy", result.getSource());
        verify(lawRepository).save(any());
    }

    @Test
    @DisplayName("LawPersistenceAdapter debe listar leyes por rol")
    void testFindLawsByRole() {
        // Arrange
        LawEntity entity = new LawEntity(1L, "Murphy", "If something can go wrong...", "murphy,prod", "dev", true);
        when(lawRepository.findByRole("dev")).thenReturn(List.of(entity));

        // Act
        List<Law> result = lawAdapter.findByRole("dev");

        // Assert
        assertEquals(1, result.size());
        assertEquals("Murphy", result.get(0).getSource());
        verify(lawRepository).findByRole("dev");
    }

    @Test
    @DisplayName("MemePersistenceAdapter debe guardar un meme")
    void testSaveMeme() {
        // Arrange
        Meme meme = new Meme(null, "Meme text", "tag1,tag2", "dev", true);
        MemeEntity entity = new MemeEntity(null, "Meme text", "tag1,tag2", "dev", true);
        entity.setId(1L);

        when(memeRepository.save(any())).thenReturn(entity);

        // Act
        Meme result = memeAdapter.save(meme);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Meme text", result.getText());
        verify(memeRepository).save(any());
    }

    @Test
    @DisplayName("MemePersistenceAdapter debe listar memes por rol")
    void testFindMemesByRole() {
        // Arrange
        MemeEntity entity = new MemeEntity(1L, "Meme text", "tag1,tag2", "dev", true);
        when(memeRepository.findByRole("dev")).thenReturn(List.of(entity));

        // Act
        List<Meme> result = memeAdapter.findByRole("dev");

        // Assert
        assertEquals(1, result.size());
        assertEquals("Meme text", result.get(0).getText());
        verify(memeRepository).findByRole("dev");
    }

    @Test
    @DisplayName("RolePersistenceAdapter debe guardar un rol")
    void testSaveRole() {
        // Arrange
        Role role = new Role(null, "Developer", "Software developer");
        RoleEntity entity = new RoleEntity(null, "Developer", "Software developer");
        entity.setId(1L);

        when(roleRepository.save(any())).thenReturn(entity);

        // Act
        Role result = roleAdapter.save(role);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Developer", result.getName());
        verify(roleRepository).save(any());
    }

    @Test
    @DisplayName("RolePersistenceAdapter debe listar todos los roles")
    void testFindAllRoles() {
        // Arrange
        RoleEntity entity1 = new RoleEntity(1L, "Developer", "Software developer");
        RoleEntity entity2 = new RoleEntity(2L, "QA", "Quality assurance");

        when(roleRepository.findAll()).thenReturn(List.of(entity1, entity2));

        // Act
        List<Role> result = roleAdapter.findAll();

        // Assert
        assertEquals(2, result.size());
        assertEquals("Developer", result.get(0).getName());
        verify(roleRepository).findAll();
    }
}
